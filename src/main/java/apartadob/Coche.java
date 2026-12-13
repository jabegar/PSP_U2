package apartadob;

/**
 * Automóvil que llega al taller para ser reparado.
 */
public class Coche {

    private final int id;

    public Coche(int id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "Coche " + id;
    }
}
