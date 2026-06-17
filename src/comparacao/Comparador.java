package comparacao;

import java.util.Stack;

import dominio.Palavra;

public interface Comparador {
	boolean comparar(Palavra primeiraPalavra, Palavra segundaPalavra);

	final class PorTamanho implements Comparador {
		@Override
		public boolean comparar(Palavra primeiraPalavra, Palavra segundaPalavra) {
			return primeiraPalavra.getTexto().length() == segundaPalavra.getTexto().length();
		}
	}

	final class PorPilhaSimples implements Comparador {
		@Override
		public boolean comparar(Palavra primeiraPalavra, Palavra segundaPalavra) {
			Stack<Character> pilha = new Stack<>();

			for (char letra : primeiraPalavra.getTexto().toCharArray()) {
				pilha.push(letra);
			}

			for (char letra : segundaPalavra.getTexto().toCharArray()) {
				if (pilha.isEmpty()) {
					return false;
				}

				pilha.pop();
			}

			return pilha.isEmpty();
		}
	}

	final class PorRecursao implements Comparador {
		@Override
		public boolean comparar(Palavra primeiraPalavra, Palavra segundaPalavra) {
			return primeiraPalavra.getTexto().length() == segundaPalavra.getTexto().length();
		}
	}
}
