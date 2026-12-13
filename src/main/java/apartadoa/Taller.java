package apartadoa;

import java.util.ArrayList;
import java.util.List;

public class Taller {
	private List<Coche> cochesEsperando;

	public Taller() {
		this.cochesEsperando = new ArrayList<Coche>();
	}

	public synchronized void llegaCoche(Coche c) {
		this.cochesEsperando.add(c);
		notify();
	}

	public synchronized void reparaCoche() {
		while (this.cochesEsperando.isEmpty()) {
			try {
				wait();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		try {
			System.out.println("Empieza a reparar el coche");
			Thread.currentThread().sleep(5000);
			this.cochesEsperando.remove(0);
			System.out.println("Termina de reparar");
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
