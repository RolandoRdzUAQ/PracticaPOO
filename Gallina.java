public class Gallina extends Animal implements Comestible {
    public Gallina(String nombre, int edad, double peso, Habitat habitat, Cuidador cuidador) {
        super(nombre, edad, peso, habitat, cuidador);
    }

    @Override
    public void hacerSonido() {
        System.out.println("Cacareo");
    }

    @Override
    public String formaDeComer() {
        return "Cocida";
    }

    @Override
    public int caloriasAportadas() {
        return 239; 
    }
}
