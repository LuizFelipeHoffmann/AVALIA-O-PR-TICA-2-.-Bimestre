package strategy;

import context.RiskContext;

public interface RiskAlgorithm {
    String calculate(RiskContext context);
}
