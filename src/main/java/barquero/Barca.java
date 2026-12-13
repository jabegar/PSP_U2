package barquero;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Semaphore;

public class Barca {
	Semaphore semaforoBarca;
	Semaphore semaforoBarquero;
	List<String> nombres;
	public Barca(Semaphore semaforoBarca, Semaphore semaforoBarquero) {
		super();
		this.semaforoBarca = semaforoBarca;
		this.semaforoBarquero = semaforoBarquero;
		this.nombres = new ArrayList<String>();
	}
	
	public void subirBarca(String nombre) {
		try {
			this.semaforoBarca.acquire();
			System.out.println(nombre + " ha subido a la barca");
			this.nombres.add(nombre);
			
			if (this.nombres.size() == 4) {
				this.semaforoBarquero.release();
			}
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	public void viajar() {
		try {
			this.semaforoBarquero.acquire();
			System.out.println("Empieza el viaje");
			Thread.currentThread().sleep(1000);
			System.out.println("Termina el viaje de " + this.nombres.get(0) + ", " + this.nombres.get(1) + ", " + this.nombres.get(2) + " y " + this.nombres.get(3));
			this.nombres.clear();
			this.semaforoBarca.release(4);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public boolean isFull() {
		return this.nombres.size() == 4;
	}
	
	
}
