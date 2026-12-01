package models;

public class CocineroHilo implements Runnable {
	private Bandeja bandeja;
	private String nombreHilo;

	public CocineroHilo(Bandeja bandeja, String nombreHilo) {
		this.bandeja = bandeja;
		this.nombreHilo = nombreHilo;
	}
	

	@Override
	public void run() {
		System.out.println("Empieza hilo " + this.nombreHilo);

		try {
			for (int i = 0; i < 12; i++) {
				Thread.currentThread().sleep(5000);
				System.out.println("Empiezo a cocinar " + this.nombreHilo + " el plato numero " + i);
				bandeja.pongoPlato("Plato " + i);
			}
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
