package ma.projet;

import java.util.List;

/**
 * Méthode générique pour lister les personnes.
 */
public class Utils {
	public static void listerPersonnes(List<? extends Personne> personnes) {
		for (Personne p : personnes) {
			p.affiche();
		}
	}
}
