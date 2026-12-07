package personnages;

import java.util.Random;

public class GrandMere extends Humain {

	private static final int TAILLE_MEMOIRE_GRAND_MERE = 5;
	private Random random = new Random();

	private enum TypeHumain {
		COMMERCANT("un commerçant"), YAKUZA("un yakuza"), RONIN("un ronin"),
		SAMOURAI("un samouraï"), TRAITRE("un traître"),
		GRAND_MERE("une grand-mère"), HABITANT("un habitant");

		private final String libelle;
		TypeHumain(String libelle) { this.libelle = libelle; }
		public String getLibelle() { return libelle; }
	}

	public GrandMere(String nom, int argent) {
		super(nom, "tisane", argent);
	}

	@Override
	protected void memoriser(Humain humain) {
		if (nbConnaissance < TAILLE_MEMOIRE_GRAND_MERE) {
			memoire[nbConnaissance] = humain;
			nbConnaissance++;
		} else {
			parler("Oh ma tête ! Je ne peux plus retenir le nom d'une personne supplémentaire !");
		}
	}

	private String humainHasard() {
		TypeHumain[] types = TypeHumain.values();
		return types[random.nextInt(types.length)].getLibelle();
	}

	public void ragoter() {
		for (int i = 0; i < nbConnaissance; i++) {
			Humain connaissance = memoire[i];
			if (connaissance instanceof Traitre) {
				parler("Je sais que " + connaissance.getNom() + " est un traître. Petit chenapan !");
			} else {
				parler("Je crois que " + connaissance.getNom() + " est " + humainHasard());
			}
		}
	}
}