package main;

import algoritmo.Comparador;
import entidades.Palavra;
import estruturas.PilhaChar;

public class Main {

	public static void main(String[] args) {
		
		Palavra p1 = new Palavra("objeto");
		Palavra p2 = new Palavra("humano");

		Comparador comparador = new Comparador(p1, p2);

		System.out.println(comparador.possuemMesmoTamanho());
	}
}
