package controllers;

import java.awt.geom.Area;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Semaphore;

import models.PeticionWeb;

public class GestionaAccesoServidorWeb {

	public static void main(String[] args) {
		Semaphore semaforo = new Semaphore(12);
		
		List<Thread> hilos = new ArrayList<Thread>();
		for (int i = 0; i < 20; i++) {
			Thread th = new Thread(new PeticionWeb(semaforo), "Peticion " + (i+1));
			hilos.add(th);
		}
		
		for (Thread th : hilos) {
			th.start();
		}

	}

}
