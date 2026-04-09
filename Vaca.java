public class Vaca extends Animal implements Comestible {
    public Vaca(String nombre, int edad, double peso, Habitat habitat, Cuidador cuidador) {
        super(nombre, edad, peso, habitat, cuidador);
    }

    @Override
    public void hacerSonido() {
        System.out.println("Mugido");
    }

    @Override
    public String formaDeComer() {
        return "Carne";
    }

    @Override
    public int caloriasAportadas() {
        return 250;
    }
}
