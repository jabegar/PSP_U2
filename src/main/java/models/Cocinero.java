package models;

import java.util.concurrent.Semaphore;

public class Cocinero implements Runnable {
	public Semaphore semaforoCocinero;
	public Semaphore semaforoCliente;

	public Cocinero(Semaphore semaforoCocinero, Semaphore semaforoCliente) {
		this.semaforoCocinero = semaforoCocinero;
		this.semaforoCliente = semaforoCliente;
	}

	public void cocinar() {
		try {
			while (true) {
				this.semaforoCliente.acquire();
				System.out.println("Empezando a cocinar");
				Thread.currentThread().sleep(2000);
				System.out.println("Plato cocinado");
				this.semaforoCocinero.release(1);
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
