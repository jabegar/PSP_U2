package apartadob;

import java.util.ArrayList;
import java.util.List;

/**
 * Apartado B: se contrata un segundo mecánico que tarda 8 segundos por coche.
 * Los dos mecánicos reparan a la vez los 20 coches de la cola compartida.
 */
public class GestionaTaller {

    private static final int NUM_COCHES = 20;

    public static void main(String[] args) throws InterruptedException {
        Taller taller = new Taller();

        for (int i = 1; i <= NUM_COCHES; i++) {
            taller.llegaCoche(new Coche(i));
        }

        Mecanico mecanico1 = new Mecanico(taller, 5000); // 5 s por coche
        Mecanico mecanico2 = new Mecanico(taller, 8000); // 8 s por coche (el nuevo)

        List<Thread> hilos = new ArrayList<>();
        hilos.add(new Thread(mecanico1, "Mecánico 1"));
        hilos.add(new Thread(mecanico2, "Mecánico 2 (nuevo)"));

        taller.cerrar(hilos.size()); // no llegan más coches

        long inicio = System.currentTimeMillis();
        for (Thread hilo : hilos) {
            hilo.start();
        }
        for (Thread hilo : hilos) {
            hilo.join(); // main espera a los dos mecánicos
        }
        long fin = System.currentTimeMillis();

        System.out.println("\n=== RESULTADO APARTADO B ===");
        System.out.println("Mecánico 1: " + mecanico1.getCochesReparados() + " coches");
        System.out.println("Mecánico 2 (nuevo): " + mecanico2.getCochesReparados() + " coches");
        System.out.println("Tiempo total: " + (fin - inicio) / 1000.0 + " segundos");
    }
}
