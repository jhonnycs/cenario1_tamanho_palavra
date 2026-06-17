package dominio;

public final class ResultadoComparacaoPalavras {
	private final Palavra primeiraPalavra;
	private final Palavra segundaPalavra;
	private final int tamanhoPrimeiraPalavra;
	private final int tamanhoSegundaPalavra;

	public ResultadoComparacaoPalavras(
			Palavra primeiraPalavra,
			Palavra segundaPalavra,
			int tamanhoPrimeiraPalavra,
			int tamanhoSegundaPalavra) {
		this.primeiraPalavra = primeiraPalavra;
		this.segundaPalavra = segundaPalavra;
		this.tamanhoPrimeiraPalavra = tamanhoPrimeiraPalavra;
		this.tamanhoSegundaPalavra = tamanhoSegundaPalavra;
	}

	public Palavra getPrimeiraPalavra() {
		return primeiraPalavra;
	}

	public Palavra getSegundaPalavra() {
		return segundaPalavra;
	}

	public int getTamanhoPrimeiraPalavra() {
		return tamanhoPrimeiraPalavra;
	}

	public int getTamanhoSegundaPalavra() {
		return tamanhoSegundaPalavra;
	}

	public boolean possuemMesmoTamanho() {
		return tamanhoPrimeiraPalavra == tamanhoSegundaPalavra;
	}
}
