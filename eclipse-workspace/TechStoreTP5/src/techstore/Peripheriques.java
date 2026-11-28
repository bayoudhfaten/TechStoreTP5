package techstore;

public class Peripheriques extends Article {
	String technologieDeConnexion;
	String interfaceAvecOrdinateur;
	public Peripheriques(int id, String ref, String nom, double prix, String technologieDeConnexion,
			String interfaceAvecOrdinateur) {
		super(id, ref, nom, prix);
		this.technologieDeConnexion = technologieDeConnexion;
		this.interfaceAvecOrdinateur = interfaceAvecOrdinateur;
	}
	public String getTechnologieDeConnexion() {
		return technologieDeConnexion;
	}
	public void setTechnologieDeConnexion(String technologieDeConnexion) {
		this.technologieDeConnexion = technologieDeConnexion;
	}
	public String getInterfaceAvecOrdinateur() {
		return interfaceAvecOrdinateur;
	}
	public void setInterfaceAvecOrdinateur(String interfaceAvecOrdinateur) {
		this.interfaceAvecOrdinateur = interfaceAvecOrdinateur;
	}
	@Override
	public String toString() {
		return "Peripheriques [technologieDeConnexion=" + technologieDeConnexion + ", interfaceAvecOrdinateur="
				+ interfaceAvecOrdinateur + ", id=" + id + ", ref=" + ref + ", nom=" + nom + ", prix=" + prix + "]";
	}
	
}
