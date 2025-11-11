package context;

import java.util.*;

public class RiskContext {
    private final Map<String, Double> parameters;
    private final List<Double> pnlSeries;
    private final List<Double> exposures;
    private final String portfolioId;

    private RiskContext(Builder b) {
        this.parameters = Collections.unmodifiableMap(new HashMap<>(b.parameters));
        this.pnlSeries = Collections.unmodifiableList(new ArrayList<>(b.pnlSeries));
        this.exposures = Collections.unmodifiableList(new ArrayList<>(b.exposures));
        this.portfolioId = b.portfolioId;
    }

    public Map<String, Double> getParameters() { return parameters; }
    public List<Double> getPnlSeries() { return pnlSeries; }
    public List<Double> getExposures() { return exposures; }
    public String getPortfolioId() { return portfolioId; }

    public static class Builder {
        private Map<String, Double> parameters = new HashMap<>();
        private List<Double> pnlSeries = new ArrayList<>();
        private List<Double> exposures = new ArrayList<>();
        private String portfolioId = "PORT-DEFAULT";

        public Builder portfolioId(String id) { this.portfolioId = id; return this; }
        public Builder param(String key, double value) { this.parameters.put(key, value); return this; }
        public Builder pnl(double v) { this.pnlSeries.add(v); return this; }
        public Builder exposure(double v) { this.exposures.add(v); return this; }
        public RiskContext build() { return new RiskContext(this); }
    }
}
