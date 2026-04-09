import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Habitat sabana = new Habitat("Sabana", 30.0, "África");
        Habitat granja = new Habitat("Granja", 20.0, "América");
        Habitat campo = new Habitat("Campo", 15.0, "Europa");

        Cuidador zoologico = new Cuidador("Carlos", 10, "Cuidador de zoológico");
        Cuidador granjero = new Cuidador("Pedro", 5, "Granjero");
        Cuidador ganadero = new Cuidador("Juan", 15, "Ganadero");

        Origen mexico = new Origen("México", "Michoacán", "Productor A");
        Origen ecuador = new Origen("Ecuador", "Guayas", "Productor B");
        Origen espana = new Origen("España", "Valencia", "Productor C");

        InformacionNutricional infoManzana = new InformacionNutricional(52.0, 10.4, 2.4, 0.3);
        InformacionNutricional infoPlatano = new InformacionNutricional(89.0, 12.2, 2.6, 1.1);
        InformacionNutricional infoNaranja = new InformacionNutricional(47.0, 9.4, 2.4, 0.9);

        Leon leon = new Leon("León", 5, 190.0, sabana, zoologico);
        Gallina gallina = new Gallina("Gallina", 2, 3.0, granja, granjero);
        Vaca vaca = new Vaca("Vaca", 4, 600.0, campo, ganadero);

        Manzana manzana = new Manzana("Roja", 0.15, 8, mexico, infoManzana);
        Platano platano = new Platano("Amarillo", 0.12, 9, ecuador, infoPlatano);
        Naranja naranja = new Naranja("Naranja", 0.20, 7, espana, infoNaranja);

        ArrayList<Object> elementos = new ArrayList<>();
        elementos.add(leon);
        elementos.add(gallina);
        elementos.add(vaca);
        elementos.add(manzana);
        elementos.add(platano);
        elementos.add(naranja);

        for (Object obj : elementos) {
            if (obj instanceof Animal) {
                ((Animal) obj).mostrarInfo();
            } else if (obj instanceof Fruta) {
                ((Fruta) obj).mostrarInfo();
            }
            System.out.println("-------------------------");
        }
    }
}
