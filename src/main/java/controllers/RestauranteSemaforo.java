package controllers;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Semaphore;

import models.BandejaSemaforo;
import models.Cocinero;
import models.ComensalSemaforo;

public class RestauranteSemaforo {

	public static void main(String[] args) {
		Semaphore semaforoCocinero = new Semaphore(0);
		Semaphore semaforoCliente = new Semaphore(0);
		Cocinero c = new Cocinero(semaforoCocinero, semaforoCliente);
		Thread thc = new Thread(c);
		List<Thread> hilos = new ArrayList<Thread>();
		hilos.add(thc);
		
		ComensalSemaforo cs = new ComensalSemaforo(semaforoCocinero, semaforoCliente);
		Thread thcs = new Thread(cs, "Juan");
		hilos.add(thcs);
		ComensalSemaforo cs2 = new ComensalSemaforo(semaforoCocinero, semaforoCliente);
		Thread thcs2 = new Thread(cs2, "Jesus");
		hilos.add(thcs2);
		ComensalSemaforo cs3 = new ComensalSemaforo(semaforoCocinero, semaforoCliente);
		Thread thcs3 = new Thread(cs3, "Jose");
		hilos.add(thcs3);
		ComensalSemaforo cs4 = new ComensalSemaforo(semaforoCocinero, semaforoCliente);
		Thread thcs4 = new Thread(cs4, "Jimena");
		hilos.add(thcs4);
		
		for (Thread th : hilos) {
			th.start();
		}
	}

}
