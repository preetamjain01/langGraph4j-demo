import org.bsc.langgraph4j.state.AgentState;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class MyState extends AgentState {
    public MyState(Map<String, Object> initData) {
        super(initData);
    }

    public String getInput() { return (String) data().get("input"); }
    public String getOutput() { return (String) data().get("output"); }

}
