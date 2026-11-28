package techstore;

public class Mobile extends AppareilInformatique {
	double appareilPhotoArriere;
	double appareilPhotoFrontal;
	int nbSim;
	long capaciteBatterie;
	public Mobile(int id, String nom, String ref, double prix, double resolutionEcran, String processeur, long ram,
			SystemeExploitation systemeExploitaion, double appareilPhotoArriere, double appareilPhotoFrontal, int nbSim,
			long capaciteBatterie) {
		super(id, nom, ref, prix, resolutionEcran, processeur, ram, systemeExploitaion);
		this.appareilPhotoArriere = appareilPhotoArriere;
		this.appareilPhotoFrontal = appareilPhotoFrontal;
		this.nbSim = nbSim;
		this.capaciteBatterie = capaciteBatterie;
	}
	public double getAppareilPhotoArriere() {
		return appareilPhotoArriere;
	}
	public void setAppareilPhotoArriere(double appareilPhotoArriere) {
		this.appareilPhotoArriere = appareilPhotoArriere;
	}
	public double getAppareilPhotoFrontal() {
		return appareilPhotoFrontal;
	}
	public void setAppareilPhotoFrontal(double appareilPhotoFrontal) {
		this.appareilPhotoFrontal = appareilPhotoFrontal;
	}
	public int getNbSim() {
		return nbSim;
	}
	public void setNbSim(int nbSim) {
		this.nbSim = nbSim;
	}
	public long getCapaciteBatterie() {
		return capaciteBatterie;
	}
	public void setCapaciteBatterie(long capaciteBatterie) {
		this.capaciteBatterie = capaciteBatterie;
	}
	@Override
	public String toString() {
		return "Mobile [appareilPhotoArriere=" + appareilPhotoArriere + ", appareilPhotoFrontal=" + appareilPhotoFrontal
				+ ", nbSim=" + nbSim + ", capaciteBatterie=" + capaciteBatterie + "]";
	}
	@Override
	public int garantirAppareil() {
	    int garantie = 0;
	    if (prix > 1000) {
	        garantie = garantie + 2;
	    } else {
	        garantie = garantie + 1;
	    }
	    return garantie;
	}
}
