package models;

import java.util.concurrent.Semaphore;

public class Coche implements Runnable {

	Semaphore semaforo;

	public Coche(Semaphore s) {
		this.semaforo = s;
	}

	@Override
	public void run() {
		try {
			semaforo.acquire();
			System.out.println("Empieza a repostar el " + Thread.currentThread().getName());
			Thread.currentThread().sleep(5000);
			System.out.println("Termina de repostar el " + Thread.currentThread().getName());
			semaforo.release();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
