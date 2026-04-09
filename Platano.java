public class Platano extends Fruta {
    public Platano(String color, double peso, int nivelDulzura, Origen origen, InformacionNutricional infoNutricional) {
        super("Plátano", color, peso, nivelDulzura, origen, infoNutricional);
    }

    @Override
    public TipoSabor tipoSabor() {
        return TipoSabor.DULCE;
    }

    @Override
    public String formaDeComer() {
        return "Crudo o frito";
    }

    @Override
    public int caloriasAportadas() {
        return (int) infoNutricional.getCalorias();
    }
}
