public class PruebasPOO {
    public static void main(String[] args) {
        System.out.println("Iniciando bateria de pruebas...");

        Habitat sabana = new Habitat("Sabana", 30.0, "África");
        Cuidador zoologico = new Cuidador("Carlos", 10, "Experto");
        Leon leon = new Leon("Simba", 5, 190.0, sabana, zoologico);

        assert leon instanceof Animal : "Error: El león no fue reconocido como Animal";
        assert !(leon instanceof Comestible) : "Error crítico: El león fue marcado como Comestible";

        Origen mexico = new Origen("México", "Michoacán", "Productor A");
        InformacionNutricional info = new InformacionNutricional(52.0, 10.4, 2.4, 0.3);
        Manzana manzana = new Manzana("Roja", 0.15, 8, mexico, info);

        assert manzana instanceof Comestible : "Error: La manzana debería implementar Comestible";
        assert manzana.tipoSabor() == TipoSabor.DULCE : "Error: La manzana no tiene sabor DULCE";
        assert manzana.caloriasAportadas() == 52 : "Error: El cálculo de calorías falló";

        System.out.println("¡Todas las pruebas pasaron exitosamente!");
    }
}
