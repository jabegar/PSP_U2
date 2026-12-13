package apartadoa;

public class GestionaTaller {

	public static void main(String[] args) {
		Taller t = new Taller();
		
		Mecanico m = new Mecanico(t);
		Thread thM = new Thread(m);
		thM.start();
		for (int i = 0; i < 20; i++) {
			t.llegaCoche(new Coche());
		}

	}

}
