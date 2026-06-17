package comparacao;

import dominio.Palavra;

interface ComparadorPalavras {
	boolean comparar(Palavra primeiraPalavra, Palavra segundaPalavra);
}

interface MedidorDeTamanho {
	int medir(Palavra palavra);
}

class MedidorPorCaracteres implements MedidorDeTamanho {
	@Override
	public int medir(Palavra palavra) {
		return palavra.getTexto().length();
	}
}

public final class ComparadorPorTamanho implements ComparadorPalavras {
	private final MedidorDeTamanho medidor = new MedidorPorCaracteres();

	@Override
	public boolean comparar(Palavra primeiraPalavra, Palavra segundaPalavra) {
		return medidor.medir(primeiraPalavra) == medidor.medir(segundaPalavra);
	}
}
