package comparacao;

import dominio.Palavra;
import dominio.ResultadoComparacaoPalavras;

public final class ComparadorPorTamanho implements ComparadorPalavras {
	private final MedidorDeTamanho medidor;

	public ComparadorPorTamanho() {
		this(new MedidorPorCaracteres());
	}

	public ComparadorPorTamanho(MedidorDeTamanho medidor) {
		this.medidor = medidor;
	}

	@Override
	public ResultadoComparacaoPalavras comparar(Palavra primeiraPalavra, Palavra segundaPalavra) {
		int tamanhoPrimeiraPalavra = medidor.medir(primeiraPalavra);
		int tamanhoSegundaPalavra = medidor.medir(segundaPalavra);

		return new ResultadoComparacaoPalavras(
				primeiraPalavra,
				segundaPalavra,
				tamanhoPrimeiraPalavra,
				tamanhoSegundaPalavra);
	}
}
