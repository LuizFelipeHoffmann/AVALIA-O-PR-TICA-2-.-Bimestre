package plant;

public final class Sensors {
    public final double temperaturaC;
    public final double pressaoBar;
    public final double radiacaoSv;
    public final boolean falhaResfriamento;

    public Sensors(double temperaturaC, double pressaoBar, double radiacaoSv, boolean falhaResfriamento) {
        this.temperaturaC = temperaturaC;
        this.pressaoBar = pressaoBar;
        this.radiacaoSv = radiacaoSv;
        this.falhaResfriamento = falhaResfriamento;
    }
}
