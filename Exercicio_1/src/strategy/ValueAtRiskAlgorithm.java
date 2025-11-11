package strategy;

import context.RiskContext;
import java.util.*;

public class ValueAtRiskAlgorithm implements RiskAlgorithm {
    @Override
    public String calculate(RiskContext context) {
        double confidence = context.getParameters().getOrDefault("confidence", 0.95);
        int n = context.getPnlSeries().size();
        double estimate = n > 0 ? -Math.abs(context.getPnlSeries().get(n - 1)) * confidence : 0.0;
        return "[VaR] portfolio=" + context.getPortfolioId() + " confidence=" + confidence + " value=" + String.format(Locale.US, "%.2f", estimate);
    }
}
