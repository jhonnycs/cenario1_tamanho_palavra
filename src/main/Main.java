package main;

import algoritmo.Comparador;
import entidades.Palavra;

public class Main {
	public static void main(String[] args) {
		
		Palavra p1 = new Palavra("objeto");
		Palavra p2 = new Palavra("humano");

		Comparador comparador = new Comparador(p1, p2);

		System.out.println("Palavra 1: " + p1.getTexto());
		System.out.println("Palavra 2: " + p2.getTexto());
		System.out.println("Possuem o mesmo tamanho? " + comparador.possuemMesmoTamanho());
	}
}
