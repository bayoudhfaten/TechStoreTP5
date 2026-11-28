package techstore;

public class OrdinateurDeBureau extends Ordinateur {
	String alimentation;

	public OrdinateurDeBureau(int id, String nom, String ref, double prix, double resolutionEcran, String processeur,
			long ram, SystemeExploitation systemeExploitaion, long disqueDur, String carteGraphique,
			String alimentation) {
		super(id, nom, ref, prix, resolutionEcran, processeur, ram, systemeExploitaion, disqueDur, carteGraphique);
		this.alimentation = alimentation;
	}

	public String getAlimentation() {
		return alimentation;
	}

	public void setAlimentation(String alimentation) {
		this.alimentation = alimentation;
	}

	@Override
	public String toString() {
		return "OrdinateurDeBureau [alimentation=" + alimentation + "]";
	}
	@Override
	public int garantirAppareil() {
	   return 1;
	}
}
