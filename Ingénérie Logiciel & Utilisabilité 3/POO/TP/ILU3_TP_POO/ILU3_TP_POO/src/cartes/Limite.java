package cartes;

public abstract class Limite extends Carte {
	protected int km;
	
	public Limite(int km) {
		this.km = km;
	}
	
	@Override
	public String toString() {
		return km + "km/h";
	}

}
