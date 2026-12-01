package models;

import java.util.concurrent.Semaphore;

public class BandejaSemaforo {
	public boolean tieneComida;
	public Semaphore semaforo;
	
	public BandejaSemaforo(boolean tieneComida, Semaphore semaforo) {
		this.tieneComida = tieneComida;
		this.semaforo = semaforo;
	}
	
	public void ponerComida() {
		try {
			Thread.currentThread().sleep(2000);
			this.tieneComida = true;
			System.out.println("Comida disponible");
			this.semaforo.release(3);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public void quitarComida() {
		System.out.println("He comido");
		try {
			this.semaforo.acquire();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		this.tieneComida = false;
	}

}
