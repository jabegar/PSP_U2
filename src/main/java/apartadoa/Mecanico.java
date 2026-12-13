package apartadoa;

public class Mecanico implements Runnable{
	public Taller taller;
	
	
	public Mecanico(Taller taller) {
		super();
		this.taller = taller;
	}


	@Override
	public void run() {
		for (int i = 0; i < 20; i++) {
			taller.reparaCoche();		
		}
	}

}
