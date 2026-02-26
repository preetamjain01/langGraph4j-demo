# LangGraph4j Demo

A demonstration project showcasing how to build and run an AI-powered agent using **LangGraph4j** with **Google Gemini AI**.

## Project Overview

This project demonstrates the core concepts of **LangGraph4j**, a Java framework for building state-based agent workflows using language models. The demo creates a simple agent that:

1. **Accepts user input** through a state management system
2. **Processes the input** via Google Gemini AI model
3. **Returns the AI-generated response** as output

The project uses a graph-based architecture where nodes represent processing steps and edges define the flow between them, making it easy to build complex multi-step AI workflows.

## Technologies Used

- **Java 17**: The primary programming language
- **LangGraph4j 1.5.0**: Framework for building stateful agent workflows
- **LangChain4j 1.11.0**: Java library for integrating language models
- **Google AI Gemini**: Advanced language model for AI responses
- **Maven**: Build and dependency management
- **SnakeYAML 2.2**: YAML configuration file parsing

## Project Structure

```
langGraph4j-demo/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   ├── LangGraphDemo.java     # Main application entry point
│   │   │   ├── MyState.java           # State class for workflow
│   │   │   └── MyTools.java           # Tool definitions for agents
│   │   └── resources/
│   │       └── config.yaml            # Configuration for Gemini API
│   └── test/
│       └── java/                      # Test files
├── pom.xml                            # Maven configuration
└── README.md                          # This file
```

## Prerequisites

Before running the project, ensure you have:

1. **Java 17 or later** installed on your system
2. **Maven** installed and configured
3. **Google Gemini API Key** - Get one from [Google AI Studio](https://aistudio.google.com/apikey)

## Setup Instructions

### Step 1: Clone or Download the Project

```bash
cd <your-directory>\langGraph4j-demo
```

### Step 2: Configure Your API Key

Edit `src/main/resources/config.yaml` and replace `"your-api-key"` with your actual Google Gemini API key:

```yaml
gemini:
  apiKey: "your-actual-api-key-here"
  modelName: "gemini-2.5-flash-lite"
  temperature: 0.7
```

**Parameters Explanation:**
- `apiKey`: Your Google Gemini API key (required)
- `modelName`: The Gemini model to use (currently using the latest available model)
- `temperature`: Controls response creativity (0.0 = deterministic, 1.0 = very random)

### Step 3: Build the Project

Using Maven:

```bash
mvn clean compile
```

This will download all dependencies and compile the project.

## Running the Project

Execute the main application:

```bash
mvn exec:java -Dexec.mainClass="LangGraphDemo"
```

Or, if you prefer to run it directly with Java after building:

```bash
mvn clean package
java -cp target/classes;target/dependency/* LangGraphDemo
```

### Expected Output

When the project runs successfully, you should see:

```
--- Executing AI Agent Node ---
Result: [AI-generated response to your query]
```

The demo currently asks: **"Explain LangGraph in one sentence."** and displays the Gemini model's response.

## How It Works

### 1. **Configuration Loading**
The application loads settings from `config.yaml` to initialize the Gemini AI model with your API key.

### 2. **State Management**
`MyState` class extends `AgentState` and manages:
- `input`: The user's question or prompt
- `output`: The AI model's response

### 3. **Workflow Graph**
The workflow is built using LangGraph4j:
- **START** → **"agent" node** → **END**
- The "agent" node executes the LLM call using Google Gemini
- Results are returned as a completed `CompletableFuture`

### 4. **Execution**
The compiled graph invokes with initial data and returns the final state containing the AI's response.

## Customization

### Modify the Query

Edit `LangGraphDemo.java` line 45 to change the input:

```java
var result = app.invoke(Map.of("input", "Your custom question here")).orElseThrow(...);
```

### Add More Nodes

Extend the workflow by adding additional nodes to the graph:

```java
workflow.addNode("another_node", state -> {
    // Your processing logic here
    return CompletableFuture.completedFuture(Map.of("key", "value"));
});
```

### Use Different Models

Change the `modelName` in `config.yaml` to use different Gemini models available in Google AI.

## MyTools Class

The project includes a `MyTools` class with a sample tool definition:

```java
@Tool("Returns the current weather for a given city")
public String getWeather(String city) {
    return "The weather in " + city + " is 22°C and sunny.";
}
```

This demonstrates how to define tools that can be called by the AI agent. Additional tools can be added here for your specific use case.

## Troubleshooting

### Issue: `config.yaml not found!`
**Solution**: Ensure `config.yaml` is in `src/main/resources/` and rebuild the project with `mvn clean compile`.

### Issue: Invalid API Key
**Solution**: Verify your Google Gemini API key is correctly entered in `config.yaml` and has not expired.

### Issue: Maven command not found
**Solution**: Install Maven or add it to your system PATH. Visit [Maven installation guide](https://maven.apache.org/install.html).

### Issue: Java version mismatch
**Solution**: Ensure Java 17 or later is installed and set as your `JAVA_HOME` environment variable.

## Dependencies

All dependencies are managed through Maven and specified in `pom.xml`:

- **langgraph4j-core** (1.5.0): Core LangGraph framework
- **langchain4j-google-ai-gemini** (1.11.0): Gemini integration
- **snakeyaml** (2.2): YAML configuration parsing

## Future Enhancements

Potential improvements to this demo:

1. **Multi-step workflows** with conditional logic
2. **Tool integration** for calling external APIs or functions
3. **Memory management** to maintain conversation context
4. **Error handling** and retry logic
5. **Streaming responses** for real-time output
6. **Unit tests** for workflow validation

## License

This project is provided as a demonstration and is open for educational purposes.

## References

- [LangGraph4j GitHub Repository](https://github.com/bsorrentino/langgraph4j)
- [LangChain4j Documentation](https://docs.langchain4j.dev/)
- [Google Gemini API Documentation](https://ai.google.dev/tutorials/python_quickstart)
- [Maven Documentation](https://maven.apache.org/)

