package apartadob;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.Semaphore;

/**
 * Recurso compartido del taller resuelto con SEMÁFOROS (java.util.concurrent).
 *
 * - mutex = new Semaphore(1): semáforo BINARIO. Exclusión mutua sobre la
 *   cola: solo un mecánico la toca a la vez, así nunca cogen el mismo coche.
 * - cochesDisponibles = new Semaphore(0): semáforo CONTADOR. Sus permisos son
 *   los coches que esperan. acquire() bloquea al mecánico si no hay coches.
 */
public class Taller {

    private final Queue<Coche> cochesEsperando = new LinkedList<>();
    private final Semaphore mutex = new Semaphore(1);
    private final Semaphore cochesDisponibles = new Semaphore(0);

    /** Un coche llega al taller y se pone a la cola. */
    public void llegaCoche(Coche coche) throws InterruptedException {
        mutex.acquire(); // fuera del try-finally: si falla, no hay que liberarlo
        try {
            cochesEsperando.add(coche);
            System.out.println(coche + " llega al taller. En espera: " + cochesEsperando.size());
        } finally {
            mutex.release();
        }
        cochesDisponibles.release(); // un permiso más = un coche más esperando
    }

    /**
     * Un mecánico coge el siguiente coche. Si no hay coches, espera.
     *
     * @return el coche a reparar, o null si el taller ha cerrado y no quedan coches.
     */
    public Coche cogerCoche() throws InterruptedException {
        cochesDisponibles.acquire(); // 1º esperamos a que haya un coche
        mutex.acquire();             // 2º entramos en la sección crítica
        try {
            return cochesEsperando.poll(); // null = aviso de fin de jornada
        } finally {
            mutex.release();
        }
    }

    /**
     * Ya no llegarán más coches. Damos un permiso extra a cada mecánico:
     * al no encontrar coche (null), termina su jornada.
     */
    public void cerrar(int numMecanicos) {
        cochesDisponibles.release(numMecanicos);
    }
}
