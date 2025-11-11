package pipeline;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class ValidationContext {
    private int failures = 0;
    private final int circuitBreakerThreshold;
    private final Deque<Validator> rollbackStack = new ArrayDeque<>();
    private final List<String> logs = new ArrayList<>();

    public ValidationContext(int circuitBreakerThreshold) {
        this.circuitBreakerThreshold = circuitBreakerThreshold;
    }

    public void log(String s) { logs.add(s); }
    public List<String> logs() { return logs; }

    public void countFailure() { failures++; }
    public int failures() { return failures; }
    public boolean shouldBreak() { return failures >= circuitBreakerThreshold; }

    public void registerRollback(Validator v) { rollbackStack.push(v); }
    public void runRollback(model.NFe doc) {
        while (!rollbackStack.isEmpty()) {
            Validator v = rollbackStack.pop();
            try { v.rollback(doc, this); log("rollback: " + v.name() + " ok"); }
            catch (Exception e) { log("rollback: " + v.name() + " failed: " + e.getMessage()); }
        }
    }
}
