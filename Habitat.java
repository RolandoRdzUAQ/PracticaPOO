public class Habitat {
    private String tipo;
    private double temperaturaPromedio;
    private String region;

    public Habitat(String tipo, double temperaturaPromedio, String region) {
        this.tipo = tipo;
        this.temperaturaPromedio = temperaturaPromedio;
        this.region = region;
    }

    @Override
    public String toString() {
        return tipo + " (" + region + ")";
    }
}
