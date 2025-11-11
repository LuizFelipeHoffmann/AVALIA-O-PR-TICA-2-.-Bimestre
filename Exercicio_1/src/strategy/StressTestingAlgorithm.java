package strategy;

import context.RiskContext;
import java.util.*;

public class StressTestingAlgorithm implements RiskAlgorithm {
    @Override
    public String calculate(RiskContext context) {
        double shock = context.getParameters().getOrDefault("stressShock", 0.10);
        double totalExp = context.getExposures().stream().mapToDouble(Double::doubleValue).sum();
        double stressedLoss = - totalExp * shock;
        return "[STRESS] portfolio=" + context.getPortfolioId() + " shock=" + shock + " value=" + String.format(Locale.US, "%.2f", stressedLoss);
    }
}
