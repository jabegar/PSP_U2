package models;

import java.util.concurrent.Semaphore;

public class Cocinero implements Runnable {
	public Semaphore semaforo;

	public Cocinero(Semaphore semaforo) {
		this.semaforo = semaforo;
	}

	public void cocinar() {
		try {
			for (int i = 0; i < 3; i++) {
				System.out.println("Empezando a cocinar");
				Thread.currentThread().sleep(4000);
				System.out.println("Plato cocinado");
				this.semaforo.release(2);
			}
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	@Override
	public void run() {
		this.cocinar();
	}

}
