package strategy;

import context.RiskContext;
import java.util.*;

public class ExpectedShortfallAlgorithm implements RiskAlgorithm {
    @Override
    public String calculate(RiskContext context) {
        double tail = context.getParameters().getOrDefault("tail", 0.05);
        List<Double> pnl = new ArrayList<>(context.getPnlSeries());
        pnl.sort(Double::compareTo);
        int k = Math.max(1, (int) Math.ceil(pnl.size() * tail));
        double sum = 0.0;
        for (int i = 0; i < k && i < pnl.size(); i++) sum += pnl.get(i);
        double es = k > 0 ? -sum / k : 0.0;
        return "[ES] portfolio=" + context.getPortfolioId() + " tail=" + tail + " value=" + String.format(Locale.US, "%.2f", es);
    }
}
