package bowling;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PartieMultiJoueursTest {

	private IPartieMultiJoueurs partie;

	@BeforeEach
	void setUp() {
		partie = new PartieMultiJoueurs();
	}

	@Test
	void exempleDeLEnonce() {
		String[] joueurs = { "Pierre", "Paul" };
		assertEquals("Prochain tir : joueur Pierre, tour n° 1, boule n° 1", partie.demarreNouvellePartie(joueurs));
		assertEquals("Prochain tir : joueur Pierre, tour n° 1, boule n° 2", partie.enregistreLancer(5));
		assertEquals("Prochain tir : joueur Paul, tour n° 1, boule n° 1", partie.enregistreLancer(3));
		assertEquals("Prochain tir : joueur Pierre, tour n° 2, boule n° 1", partie.enregistreLancer(10));
		assertEquals("Prochain tir : joueur Pierre, tour n° 2, boule n° 2", partie.enregistreLancer(7));
		assertEquals("Prochain tir : joueur Paul, tour n° 2, boule n° 1", partie.enregistreLancer(3));
		assertEquals(18, partie.scorePour("Pierre"));
		assertEquals(10, partie.scorePour("Paul"));
	}

	@Test
	void joueurInconnu() {
		partie.demarreNouvellePartie(new String[] { "Pierre", "Paul" });
		IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
				() -> partie.scorePour("Jacques"));
		assertEquals("Joueur inconnu", e.getMessage());
	}

	@Test
	void tableauNull() {
		assertThrows(IllegalArgumentException.class, () -> partie.demarreNouvellePartie(null));
	}

	@Test
	void tableauVide() {
		assertThrows(IllegalArgumentException.class, () -> partie.demarreNouvellePartie(new String[0]));
	}

	@Test
	void deuxJoueursAvecLeMemeNom() {
		assertThrows(IllegalArgumentException.class,
				() -> partie.demarreNouvellePartie(new String[] { "Pierre", "Pierre" }));
	}

	@Test
	void lancerAvantLeDebut() {
		assertThrows(IllegalStateException.class, () -> partie.enregistreLancer(5));
	}

	@Test
	void partieCompleteADeuxJoueurs() {
		partie.demarreNouvellePartie(new String[] { "Pierre", "Paul" });
		// 9 premiers tours : Pierre fait un strike, Paul fait 1 + 1
		String message = "";
		for (int tour = 1; tour <= 9; tour++) {
			partie.enregistreLancer(10);
			partie.enregistreLancer(1);
			message = partie.enregistreLancer(1);
		}
		assertEquals("Prochain tir : joueur Pierre, tour n° 10, boule n° 1", message);
		// 10e tour de Pierre : 3 strikes
		partie.enregistreLancer(10);
		partie.enregistreLancer(10);
		assertEquals("Prochain tir : joueur Paul, tour n° 10, boule n° 1", partie.enregistreLancer(10));
		// 10e tour de Paul
		partie.enregistreLancer(1);
		assertEquals("Partie terminée", partie.enregistreLancer(1));
		assertEquals(300, partie.scorePour("Pierre"));
		assertEquals(20, partie.scorePour("Paul"));
	}

	@Test
	void unSeulJoueur() {
		assertEquals("Prochain tir : joueur Emma, tour n° 1, boule n° 1",
				partie.demarreNouvellePartie(new String[] { "Emma" }));
		assertEquals("Prochain tir : joueur Emma, tour n° 2, boule n° 1", partie.enregistreLancer(10));
	}

	@Test
	void nouvellePartieRemetLesScoresAZero() {
		partie.demarreNouvellePartie(new String[] { "Pierre" });
		partie.enregistreLancer(8);
		partie.demarreNouvellePartie(new String[] { "Pierre" });
		assertEquals(0, partie.scorePour("Pierre"));
	}

	@Test
	void lancerApresLaFin() {
		partie.demarreNouvellePartie(new String[] { "Pierre" });
		for (int i = 0; i < 20; i++) {
			partie.enregistreLancer(0);
		}
		assertThrows(IllegalStateException.class, () -> partie.enregistreLancer(0));
	}
}