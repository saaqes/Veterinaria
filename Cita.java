
public class Cita {
    String fecha;
    String hora;
    String motivo;
    Mascota mascota;

    public Cita(String fecha, String hora, String motivo, Mascota mascota) {
        this.fecha = fecha;
        this.hora = hora;
        this.motivo = motivo;
        this.mascota = mascota;
    }

    public void mostrarInfo() {
        System.out.println("Cita para " + mascota.nombre + " (" + mascota.tipoAnimal + ") el " + fecha + 
                           " a las " + hora + " por " + motivo + ".");
    }
}
