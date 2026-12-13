package barquero;

import java.util.List;
import java.util.ArrayList;
import java.util.concurrent.Semaphore;

public class GestionaBarca {

	public static void main(String[] args) {
		long inicio = System.currentTimeMillis();
		
		Semaphore semaforoBarca = new Semaphore(4);
		Semaphore semaforoBarquero = new Semaphore(0);
		Barca barca = new Barca(semaforoBarca, semaforoBarquero);
		
		List<Thread> lista = new ArrayList<Thread>();
		
		Barquero barquero = new Barquero(barca);
		Thread thBarquero = new Thread(barquero);
		
		thBarquero.start();
		lista.add(thBarquero);
		
		for (int i = 0; i < 12; i++) {
			Turista t = new Turista(barca, "Turista " + i);
			Thread th = new Thread(t);
			th.start();
			lista.add(th);
		}
		
		for (Thread thread : lista) {
			try {
				thread.join();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
		long fin = System.currentTimeMillis();
		
		System.out.println("Ha tardado " + (fin - inicio) + " ms");

	}

}
