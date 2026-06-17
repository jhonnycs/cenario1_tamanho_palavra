package main;

import comparacao.ComparadorPorTamanho;
import dominio.Palavra;

public class Main {
	public static void main(String[] args) {
		Palavra primeiraPalavra = new Palavra("objeto");
		Palavra segundaPalavra = new Palavra("humano");

		Comparador comparadorLenght = new ComparadorPorTamanho();
		Comparador comparadorPilha = new ComparadorPorPilha();
		

		boolean possuemMesmoTamanho = comparador.comparar(primeiraPalavra, segundaPalavra);
		boolean possuemMesmoTamanho = comparadorPilha.compararPilhaSimples(primeiraPalavra, segundaPalavra);
		boolean possuemMesmoTamanho = comparadorPilha.compararPilhaDoidona(primeiraPalavra, segundaPalavra);
	}

}
