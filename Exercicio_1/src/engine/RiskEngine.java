package engine;

import strategy.RiskAlgorithm;
import context.RiskContext;

public class RiskEngine {
    private RiskAlgorithm strategy;

    public RiskEngine(RiskAlgorithm strategy) { this.strategy = strategy; }
    public void setStrategy(RiskAlgorithm strategy) { this.strategy = strategy; }

    public String compute(RiskContext context) {
        if (strategy == null) throw new IllegalStateException("No strategy configured");
        return strategy.calculate(context);
    }
}
