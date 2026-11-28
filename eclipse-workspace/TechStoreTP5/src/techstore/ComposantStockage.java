package techstore;

public class ComposantStockage extends Article implements Garantissable {
	int capacite;

	public ComposantStockage(int id, String ref, String nom, double prix, int capacite) {
		super(id, ref, nom, prix);
		this.capacite = capacite;
	}
	@Override
	public int garantirAppareil() {
	    int garantie = 0;
	    if (capacite <= 500) {
	        garantie = garantie + 1;
	    } else {
	        garantie = garantie + 2;
	    }
	    return garantie;
	}
	public int getCapacite() {
		return capacite;
	}
	public void setCapacite(int capacite) {
		this.capacite = capacite;
	}
	@Override
	public String toString() {
		return "ComposantStockage [capacite=" + capacite + ", id=" + id + ", ref=" + ref + ", nom=" + nom + ", prix="
				+ prix + "]";
	}
	
	    
}
