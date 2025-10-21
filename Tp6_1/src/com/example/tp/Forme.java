package com.example.tp;

public class Forme {
	protected String couleur;

	public Forme(String couleur) {
		this.couleur = couleur;
	}

	public void dessiner() {
		System.out.println("Dessiner une forme de couleur " + couleur);
	}

	public double aire() {
		return 0.0; // Valeur par défaut
	}
}
