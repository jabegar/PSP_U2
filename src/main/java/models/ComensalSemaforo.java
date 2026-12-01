package models;

import java.util.concurrent.Semaphore;

public class ComensalSemaforo implements Runnable {
	public Semaphore semaforoCocinero;
	public Semaphore semaforoCliente;

	public ComensalSemaforo(Semaphore semaforoCocinero, Semaphore semaforoCliente) {
		this.semaforoCocinero = semaforoCocinero;
		this.semaforoCliente = semaforoCliente;
	}

	public void comer() {
		try {
			this.semaforoCliente.release(1);
			this.semaforoCocinero.acquire();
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
