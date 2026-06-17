package comparacao;

import dominio.Palavra;

public interface Comparador {
	boolean comparar(Palavra primeiraPalavra, Palavra segundaPalavra);

	final class PorTamanho implements Comparador {
		@Override
		public boolean comparar(Palavra primeiraPalavra, Palavra segundaPalavra) {
			return false;
		}
	}

	final class PorPilhaSimples implements Comparador {
		@Override
		public boolean comparar(Palavra primeiraPalavra, Palavra segundaPalavra) {
			return false;
		}
	}

	final class PorRecursao implements Comparador {
		@Override
		public boolean comparar(Palavra primeiraPalavra, Palavra segundaPalavra) {
			return false;
		}
	}
}
