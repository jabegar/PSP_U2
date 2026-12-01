package models;

import java.util.concurrent.Semaphore;

public class PeticionWeb implements Runnable {

	Semaphore semaforo;
	
	public PeticionWeb(Semaphore semaforo) {
		super();
		this.semaforo = semaforo;
	}
	public void realizaRequest() {
		try {
			this.semaforo.acquire();
			System.out.println("Empieza la peticion " + Thread.currentThread().getName());
			Thread.currentThread().sleep(2000);
			System.out.println("Termina la peticion " + Thread.currentThread().getName());
			this.semaforo.release();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	@Override
	public void run() {
		this.realizaRequest();
	}

}
