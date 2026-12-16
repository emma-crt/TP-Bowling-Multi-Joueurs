package bowling;

import java.util.LinkedHashMap;
import java.util.Map;


public class PartieMultiJoueurs implements IPartieMultiJoueurs {

	
	private final Map<String, PartieMonoJoueur> parties = new LinkedHashMap<>();

	
	private String[] joueurs;

	
	private int indiceJoueurCourant;

	@Override
	public String demarreNouvellePartie(String[] nomsDesJoueurs) throws IllegalArgumentException {
		if (nomsDesJoueurs == null || nomsDesJoueurs.length == 0) {
			throw new IllegalArgumentException("Il faut au moins un joueur");
		}
		parties.clear();
		for (String nom : nomsDesJoueurs) {
			if (parties.containsKey(nom)) {
				throw new IllegalArgumentException("Deux joueurs ont le même nom : " + nom);
			}
			parties.put(nom, new PartieMonoJoueur());
		}
		joueurs = nomsDesJoueurs.clone();
		indiceJoueurCourant = 0;
		return prochainTir();
	}

	@Override
	public String enregistreLancer(int nombreDeQuillesAbattues) throws IllegalStateException {
		if (joueurs == null) {
			throw new IllegalStateException("La partie n'est pas démarrée");
		}
		boolean leTourContinue = partieCourante().enregistreLancer(nombreDeQuillesAbattues);
		if (!leTourContinue) {
			
			indiceJoueurCourant = (indiceJoueurCourant + 1) % joueurs.length;
		}
		if (estTerminee()) {
			return "Partie terminée";
		}
		return prochainTir();
	}

	@Override
	public int scorePour(String nomDuJoueur) throws IllegalArgumentException {
		PartieMonoJoueur partie = parties.get(nomDuJoueur);
		if (partie == null) {
			throw new IllegalArgumentException("Joueur inconnu");
		}
		return partie.score();
	}

	
	private boolean estTerminee() {
		return parties.get(joueurs[joueurs.length - 1]).estTerminee();
	}

	private PartieMonoJoueur partieCourante() {
		return parties.get(joueurs[indiceJoueurCourant]);
	}

	private String prochainTir() {
		PartieMonoJoueur partie = partieCourante();
		return String.format("Prochain tir : joueur %s, tour n° %d, boule n° %d",
				joueurs[indiceJoueurCourant], partie.numeroTourCourant(), partie.numeroProchainLancer());
	}
}
