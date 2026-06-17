package main;

import comparacao.ComparadorPalavras;
import comparacao.ComparadorPorTamanho;
import dominio.Palavra;
import dominio.ResultadoComparacaoPalavras;

public class Main {
	public static void main(String[] args) {
		Palavra primeiraPalavra = new Palavra("objeto");
		Palavra segundaPalavra = new Palavra("humano");

		ComparadorPalavras comparador = new ComparadorPorTamanho();
		ResultadoComparacaoPalavras resultado = comparador.comparar(primeiraPalavra, segundaPalavra);

		System.out.println("Primeira palavra: " + resultado.getPrimeiraPalavra().getTexto());
		System.out.println("Segunda palavra: " + resultado.getSegundaPalavra().getTexto());
		System.out.println("Tamanho da primeira palavra: " + resultado.getTamanhoPrimeiraPalavra());
		System.out.println("Tamanho da segunda palavra: " + resultado.getTamanhoSegundaPalavra());
		System.out.println("Possuem o mesmo tamanho? " + formatarResposta(resultado.possuemMesmoTamanho()));
	}

	private static String formatarResposta(boolean possuemMesmoTamanho) {
		return possuemMesmoTamanho ? "Sim" : "Nao";
	}
}
