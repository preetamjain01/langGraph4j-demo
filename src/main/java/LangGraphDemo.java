import dev.langchain4j.model.googleai.GoogleAiGeminiChatModel;
import org.bsc.langgraph4j.StateGraph;
import org.yaml.snakeyaml.Yaml;

import java.io.InputStream;
import java.util.*;
import java.util.concurrent.CompletableFuture;

import static org.bsc.langgraph4j.StateGraph.START;
import static org.bsc.langgraph4j.StateGraph.END;

public class LangGraphDemo {
    public static void main(String[] args) throws Exception {
        // 1. Load Config from src/main/resources/config.yaml
        Yaml yaml = new Yaml();
        InputStream inputStream = LangGraphDemo.class
                .getClassLoader()
                .getResourceAsStream("config.yaml");

        if (inputStream == null) throw new RuntimeException("config.yaml not found!");

        Map<String, Map<String, Object>> config = yaml.load(inputStream);
        Map<String, Object> geminiConfig = config.get("gemini");

        // 2. Initialize Gemini Model using config values
        GoogleAiGeminiChatModel model = GoogleAiGeminiChatModel.builder()
                .apiKey((String) geminiConfig.get("apiKey"))
                .modelName((String) geminiConfig.get("modelName"))
                .temperature((Double) geminiConfig.get("temperature"))
                .build();

        // 3. Define the Graph
        StateGraph<MyState> workflow = new StateGraph<>(MyState::new);

        // 4. Add a Node (LLM Call)
        workflow.addNode("agent", state -> {
            System.out.println("--- Executing AI Agent Node ---");
            String response = model.chat(state.getInput());

            // Wrap the result in a completed future to satisfy LangGraph4j's async requirement
            return CompletableFuture.completedFuture(Map.of("output", response));
        });

        // 5. Set Edges
        workflow.addEdge(START, "agent");
        workflow.addEdge("agent", END);

        // 6. Compile and Invoke
        var app = workflow.compile();
        MyState result = app.invoke(Map.of("input", "Explain LangGraph in one sentence.")).orElseThrow(() -> new RuntimeException("Workflow failed to return a result"));
        System.out.println("Result: " + result.getOutput());

        // MyState result = app.invoke(Map.of("input","What is the capital of France?")).orElseThrow(() -> new RuntimeException("Workflow failed to return a result"));
        // System.out.println("Result: " + result.getOutput());
    }
}