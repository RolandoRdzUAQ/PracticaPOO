public class Origen {
    private String pais;
    private String region;
    private String productor;

    public Origen(String pais, String region, String productor) {
        this.pais = pais;
        this.region = region;
        this.productor = productor;
    }

    @Override
    public String toString() {
        return pais;
    }
}
