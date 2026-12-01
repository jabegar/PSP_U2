package controllers;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Semaphore;

import models.BandejaSemaforo;
import models.Cocinero;
import models.ComensalSemaforo;

public class RestauranteSemaforo {

	public static void main(String[] args) {
		Semaphore s = new Semaphore(0);
		Cocinero c = new Cocinero(s);
		Thread thc = new Thread(c);
		List<Thread> hilos = new ArrayList<Thread>();
		hilos.add(thc);
		
		ComensalSemaforo cs = new ComensalSemaforo(s);
		Thread thcs = new Thread(cs, "Juan");
		hilos.add(thcs);
		ComensalSemaforo cs2 = new ComensalSemaforo(s);
		Thread thcs2 = new Thread(cs2, "Jesus");
		hilos.add(thcs2);
		ComensalSemaforo cs3 = new ComensalSemaforo(s);
		Thread thcs3 = new Thread(cs3, "Jose");
		hilos.add(thcs3);
		ComensalSemaforo cs4 = new ComensalSemaforo(s);
		Thread thcs4 = new Thread(cs4, "Jimena");
		hilos.add(thcs4);
		
		for (Thread th : hilos) {
			th.start();
		}
	}

}
