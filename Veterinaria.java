import java.util.Scanner;

public class Veterinaria {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingresa el nombre de la mascota:");
        String nombre1 = scanner.nextLine();
        System.out.println("Ingresa el tipo de animal:");
        String tipo1 = scanner.nextLine();
        System.out.println("Ingresa la edad:");
        Integer edad1 = Integer.parseInt(scanner.nextLine());
        Mascota mascota1 = new Mascota(nombre1, tipo1, edad1);

        System.out.println("Ingresa el nombre de la segunda mascota:");
        String nombre2 = scanner.nextLine();
        System.out.println("Ingresa el tipo de animal:");
        String tipo2 = scanner.nextLine();
        System.out.println("Ingresa la edad:");
        Integer edad2 = Integer.parseInt(scanner.nextLine());
        Mascota mascota2 = new Mascota(nombre2, tipo2, edad2);

        System.out.println("Ingresa la fecha de la primera cita (ejemplo. 12-09-2025):");
        String fecha1 = scanner.nextLine();
        System.out.println("Ingresa la hora (ej. 10:00 AM):");
        String hora1 = scanner.nextLine();
        System.out.println("Ingresa el motivo:");
        String motivo1 = scanner.nextLine();
        Cita cita1 = new Cita(fecha1, hora1, motivo1, mascota1);

        System.out.println("Ingresa la fecha de la segunda cita (ej. 13-09-2025):");
        String fecha2 = scanner.nextLine();
        System.out.println("Ingresa la hora (ej. 3:00 PM):");
        String hora2 = scanner.nextLine();
        System.out.println("Ingresa el motivo:");
        String motivo2 = scanner.nextLine();
        Cita cita2 = new Cita(fecha2, hora2, motivo2, mascota2);

        cita1.mostrarInfo();
        System.out.println();
        cita2.mostrarInfo();

        scanner.close();
    }
}
