package apartadob;

/**
 * Tarea del mecánico. Implementa Runnable (así podría heredar de otra clase).
 * Repara un coche cada vez; al terminar, el coche sale y coge el siguiente.
 */
public class Mecanico implements Runnable {

    private final Taller taller;
    private final long tiempoReparacion; // milisegundos
    private int cochesReparados = 0;

    public Mecanico(Taller taller, long tiempoReparacion) {
        this.taller = taller;
        this.tiempoReparacion = tiempoReparacion;
    }

    @Override
    public void run() {
        String nombre = Thread.currentThread().getName();
        try {
            Coche coche;
            while ((coche = taller.cogerCoche()) != null) {
                System.out.println(nombre + " empieza a reparar el " + coche);
                Thread.sleep(tiempoReparacion); // simulamos la reparación
                cochesReparados++;
                System.out.println(nombre + " ha reparado el " + coche + ", que sale del taller.");
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt(); // restaura la marca
        }
        System.out.println(nombre + " termina. Coches reparados: " + cochesReparados);
    }

    public int getCochesReparados() {
        return cochesReparados;
    }
}
