package plant;

public class PlantContext {
    private Sensors sensors = new Sensors(25, 1, 0, false);
    private boolean manutencaoAtiva = false;
    private long over400SinceMs = -1;
    private long nowMs = 0;

    public void tick(long advanceMs, Sensors s) {
        this.nowMs += Math.max(0, advanceMs);
        this.sensors = s;
        if (s.temperaturaC > 400.0) {
            if (over400SinceMs < 0) over400SinceMs = nowMs;
        } else {
            over400SinceMs = -1;
        }
    }

    public Sensors sensors() { return sensors; }
    public boolean isManutencaoAtiva() { return manutencaoAtiva; }
    public void setManutencaoAtiva(boolean ativa) { this.manutencaoAtiva = ativa; }
    public long nowMs() { return nowMs; }
    public boolean acima400PorMaisDe30s() {
        return over400SinceMs >= 0 && (nowMs - over400SinceMs) >= 30_000;
    }
}
