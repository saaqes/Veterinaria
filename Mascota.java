public class Mascota {
    String nombre;
    String tipoAnimal;
    Integer edad;

    public Mascota(String nombre, String tipoAnimal, Integer edad) {
        this.nombre = nombre;
        this.tipoAnimal = tipoAnimal;
        this.edad = edad;
    }

    public void mostrarInfo() {
        System.out.println("El nombre es: " + nombre);
        System.out.println("El tipo de animal es: " + tipoAnimal);
        System.out.println("La edad es: " + edad);
    }
}
