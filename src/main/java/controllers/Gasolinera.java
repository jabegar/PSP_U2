package controllers;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Semaphore;

import models.Coche;

public class Gasolinera {
	public static void main(String[] args) {
		Semaphore semaforo = new Semaphore(3);
		
		List<Thread> hilos = new ArrayList<Thread>();
		for (int i = 0; i < 8; i++) {
			Coche c = new Coche(semaforo);
			Thread th = new Thread(c, "Coche "+ (i+1));
			hilos.add(th);
		}
		
		for (Thread h : hilos) {
			h.start();
		}

	}

}
