public class Naranja extends Fruta {
    public Naranja(String color, double peso, int nivelDulzura, Origen origen, InformacionNutricional infoNutricional) {
        super("Naranja", color, peso, nivelDulzura, origen, infoNutricional);
    }

    @Override
    public TipoSabor tipoSabor() {
        return TipoSabor.CITRICO;
    }

    @Override
    public String formaDeComer() {
        return "En jugo o gajos";
    }

    @Override
    public int caloriasAportadas() {
        return (int) infoNutricional.getCalorias();
    }
}
