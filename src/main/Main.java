package main;

import comparacao.Comparador;
import dominio.Palavra;

public class Main {
	public static void main(String[] args) {
		Palavra primeiraPalavra = new Palavra("objeto");
		Palavra segundaPalavra = new Palavra("humano");

		Comparador comparadorPorTamanho = new Comparador.PorTamanho();
		Comparador comparadorPorPilhaSimples = new Comparador.PorPilhaSimples();
		Comparador comparadorPorRecursao = new Comparador.PorRecursao();

		boolean resultadoPorTamanho = comparadorPorTamanho.comparar(primeiraPalavra, segundaPalavra);
		boolean resultadoPorPilhaSimples = comparadorPorPilhaSimples.comparar(primeiraPalavra, segundaPalavra);
		boolean resultadoPorRecursao = comparadorPorRecursao.comparar(primeiraPalavra, segundaPalavra);
	}

}
