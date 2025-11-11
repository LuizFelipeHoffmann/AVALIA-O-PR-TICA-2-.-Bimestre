package engine;

import strategy.ExpectedShortfallAlgorithm;
import strategy.StressTestingAlgorithm;
import strategy.ValueAtRiskAlgorithm;
import strategy.RiskAlgorithm;

public class RiskAlgorithmFactory {
    public static RiskAlgorithm of(RiskType type) {
        switch (type) {
            case VAR: return new ValueAtRiskAlgorithm();
            case ES: return new ExpectedShortfallAlgorithm();
            case STRESS: return new StressTestingAlgorithm();
            default: throw new IllegalArgumentException("Unknown type: " + type);
        }
    }
}
