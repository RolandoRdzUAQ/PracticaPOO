public class Manzana extends Fruta {
    public Manzana(String color, double peso, int nivelDulzura, Origen origen, InformacionNutricional infoNutricional) {
        super("Manzana", color, peso, nivelDulzura, origen, infoNutricional);
    }

    @Override
    public TipoSabor tipoSabor() {
        return TipoSabor.DULCE;
    }

    @Override
    public String formaDeComer() {
        return "Cruda o en postres";
    }

    @Override
    public int caloriasAportadas() {
        return (int) infoNutricional.getCalorias();
    }
}
