package barquero;

public class Turista implements Runnable{
	private Barca barca;
	private String nombre;
	
	public Turista(Barca barca, String nombre) {
		this.barca = barca;
		this.nombre = nombre;
	}
	@Override
	public void run() {
		double espera = Math.random() * 2000;
		try {
			Thread.currentThread().sleep((long) espera);
			barca.subirBarca(nombre);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
}
