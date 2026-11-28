package techstore;

public class Article {
	int id;
	String ref;
	String nom;
	double prix;
	public Article(int id, String ref, String nom, double prix) {
		super();
		this.id = id;
		this.ref = ref;
		this.nom = nom;
		this.prix = prix;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getRef() {
		return ref;
	}
	public void setRef(String ref) {
		this.ref = ref;
	}
	public String getNom() {
		return nom;
	}
	public void setNom(String nom) {
		this.nom = nom;
	}
	public double getPrix() {
		return prix;
	}
	public void setPrix(double prix) {
		this.prix = prix;
	}
	@Override
	public String toString() {
		return "Article [id=" + id + ", ref=" + ref + ", nom=" + nom + ", prix=" + prix + "]";
	}
}
