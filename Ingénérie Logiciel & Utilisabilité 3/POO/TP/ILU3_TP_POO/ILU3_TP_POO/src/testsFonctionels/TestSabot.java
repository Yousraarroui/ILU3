package testsFonctionels;

import java.util.Iterator;

import cartes.Borne;
import cartes.Carte;
import jeu.Sabot;

public class TestSabot {
	 public static void main(String[] args) {
	        // Créer un tableau de cartes pour initialiser le sabot
	        Carte[] cartes = new Carte[5];
	        cartes[0] = new Borne(25);
	        cartes[1] = new Borne(50);
	        cartes[2] = new Borne(75);
	        cartes[3] = new Borne(100);
	        cartes[4] = new Borne(200);

	        Sabot sabot = new Sabot(cartes);

	        // Tester la méthode piocher
	        while (!sabot.estVide()) {
	            System.out.println("Je pioche " + sabot.piocher());
	        }

	        // Ajouter quelques cartes au sabot
	        sabot.ajouterCarte(new Borne(25));
	        sabot.ajouterCarte(new Borne(50));

	        // Tester l'itérateur et remove
	        Iterator<Carte> it = sabot.iterator();
	        while (it.hasNext()) {
	            Carte carte = it.next();
	            if (carte.toString().equals("25KM")) {
	                it.remove(); // Supprimer la carte 25KM
	            }
	        }

	        // Afficher les cartes restantes après suppression
	        while (!sabot.estVide()) {
	            System.out.println("Je pioche " + sabot.piocher());
	        }
	    }
}
