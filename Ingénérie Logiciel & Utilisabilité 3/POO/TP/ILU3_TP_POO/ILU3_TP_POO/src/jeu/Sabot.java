package jeu;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

import cartes.Carte;

public class Sabot implements Iterable<Carte>{
	private Carte[] cartes;
	private int nbCartes;	
	private int modCount = 0;
	
	public Sabot(Carte[] cartes) {
		this.cartes = cartes;
		this.nbCartes = cartes.length;
	}
	
	public boolean estVide() {
		return nbCartes == 0;
	}
	
	public void ajouterCarte(Carte carte) {
		if (nbCartes >= cartes.length) {
			throw new IllegalStateException("Le sabot est plein, impossible d'ajouter plus de cartes.");
		}
		cartes[nbCartes++] = carte;
		modCount++;
	}
	
	// Méthode pour piocher la première carte
    public Carte piocher() {
        if (estVide()) {
            throw new NoSuchElementException("Le sabot est vide.");
        }
        Carte piochee = cartes[0];

        // Décaler les cartes restantes vers la gauche en utilisant System.arraycopy
        System.arraycopy(cartes, 1, cartes, 0, nbCartes - 1);
        cartes[--nbCartes] = null; // Réduire le nombre de cartes et libérer la dernière position
		modCount++; // Incrémentation du compteur de modifications
        return piochee;
    }
	
	@Override
    public Iterator<Carte> iterator() {
        return new Iterator<Carte>() {
            private int index = 0;
            private int expectedModCount = modCount; // Pour gérer les modifications concurrentes

            @Override
            public boolean hasNext() {
                // Vérifier si une modification non autorisée a été faite
                if (expectedModCount != modCount) {
                    throw new ConcurrentModificationException();
                }
                return index < nbCartes;
            }

            @Override
            public Carte next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                return cartes[index++];
            }

            @Override
            public void remove() {
                if (index == 0) {
                    throw new IllegalStateException("Impossible de supprimer un élément avant d'appeler next()");
                }
                if (expectedModCount != modCount) {
                    throw new ConcurrentModificationException();
                }

                // Décale les cartes à gauche pour supprimer l'élément en utilisant System.arraycopy
                System.arraycopy(cartes, index, cartes, index - 1, nbCartes - index);
                cartes[--nbCartes] = null; // Décrémente le nombre de cartes
                index--; // Remet l'index au bon endroit
                modCount++; // Met à jour le compteur de modifications
                expectedModCount = modCount;
            }
        };
    }
	
	
}
