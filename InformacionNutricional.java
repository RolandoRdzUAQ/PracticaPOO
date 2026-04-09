public class InformacionNutricional {
    private double calorias;
    private double azucar;
    private double fibra;
    private double proteinas;

    public InformacionNutricional(double calorias, double azucar, double fibra, double proteinas) {
        this.calorias = calorias;
        this.azucar = azucar;
        this.fibra = fibra;
        this.proteinas = proteinas;
    }

    public double getCalorias() {
        return calorias;
    }
}
