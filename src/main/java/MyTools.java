import dev.langchain4j.agent.tool.Tool;

public class MyTools {
    @Tool("Returns the current weather for a given city")
    public String getWeather(String city) {
        return "The weather in " + city + " is 22°C and sunny.";
    }
}