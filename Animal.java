public abstract class Animal {
    protected String nombre;
    protected int edad;
    protected double peso;
    protected Habitat habitat;
    protected Cuidador cuidador;

    public Animal(String nombre, int edad, double peso, Habitat habitat, Cuidador cuidador) {
        this.nombre = nombre;
        this.edad = edad;
        this.peso = peso;
        this.habitat = habitat;
        this.cuidador = cuidador;
    }

    public abstract void hacerSonido();
    
    public void mostrarInfo() {
        System.out.println("Animal: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Peso: " + peso + " kg");
        System.out.println("Hábitat: " + habitat);
        System.out.print("Sonido: ");
        hacerSonido();
        if (this instanceof Comestible) {
            System.out.println("Comestible: Sí");
            System.out.println("Forma de comer: " + ((Comestible) this).formaDeComer());
        } else {
            System.out.println("Comestible: No");
        }
    }
}
