package barquero;

public class Barquero implements Runnable{
	private Barca barca;
	
	public Barquero(Barca barca) {
		this.barca = barca;
	}
	
	public void run() {
		for (int i = 0; i < 3; i++) {
			this.barca.viajar();			
		}
	}
	
}
