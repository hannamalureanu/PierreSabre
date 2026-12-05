package personnages;

public class Humain {
	private String nom;
	private String boisson;
	protected int argent;

	protected int nbConnaissance;
	protected Humain[] memoire;

	protected int tailleMemoire = 30;

	public Humain(String nom, String boisson, int argent) {
		this.nom = nom;
		this.boisson = boisson;
		this.argent = argent;

		this.nbConnaissance = 0;
		this.memoire = new Humain[tailleMemoire];
	}

	public String getNom() {
		return nom;
	}

	public int getArgent() {
		return argent;
	}

	protected void parler(String texte) {
		System.out.println("(" + nom + ") - " + texte);
	}

	public void direBonjour() {
		parler("Bonjour ! Je m'appelle " + nom + " et j'aime boire du " + boisson + ".");
	}

	public void boire() {
		parler("Mmmm, un bon verre de " + boisson + " ! GLOUPS !");
	}

	public void acheter(String bien, int prix) {
		if (argent >= prix) {
			parler("J'ai " + argent + " sous en poche. Je vais pouvoir m'offrir " + bien + " à " + prix + " sous");
			argent -= prix;
		} else {
			parler("Je n'ai plus que " + argent + " sous en poche. Je ne peux même pas m'offrir " + bien + " à " + prix
					+ " sous.");
		}
	}

	public void gagnerArgent(int gain) {
		argent += gain;
	}

	public void perdreArgent(int perte) {
		argent -= perte;
	}

	protected void memoriser(Humain humain) {
		if (nbConnaissance < tailleMemoire) {
			memoire[nbConnaissance] = humain;
			nbConnaissance++;
		} else {
			for (int i = 0; i < tailleMemoire - 1; i++) {
				memoire[i] = memoire[i + 1];
			}
			memoire[tailleMemoire - 1] = humain;
		}
	}

	private void repondre(Humain humain) {
		direBonjour();
		memoriser(humain);
	}

	public void faireConnaissanceAvec(Humain autreHumain) {
		direBonjour();
		autreHumain.repondre(this);
		memoriser(autreHumain);
	}

	public void listerConnaissance() {
		if (nbConnaissance == 0) {
			parler("Je ne connais personne.");
			return;
		}

		String liste = "";
		for (int i = 0; i < nbConnaissance; i++) {
			liste += memoire[i].getNom();
			if (i < nbConnaissance - 1) {
				liste += ", ";
			}
		}
		parler("Je connais beaucoup de monde dont : " + liste);
	}
}
