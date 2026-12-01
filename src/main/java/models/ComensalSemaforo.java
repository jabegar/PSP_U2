package models;

import java.util.concurrent.Semaphore;

public class ComensalSemaforo implements Runnable {
	public Semaphore semaforo;

	public ComensalSemaforo(Semaphore semaforo) {
		this.semaforo = semaforo;
	}

	public void comer() {
		try {
			this.semaforo.acquire();
			System.out.println(Thread.currentThread().getName() + " dice: he comido");
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public void run() {
		this.comer();
	}
}
