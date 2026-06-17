package comparacao;

import dominio.Palavra;
import dominio.ResultadoComparacaoPalavras;

public interface ComparadorPalavras {
	ResultadoComparacaoPalavras comparar(Palavra primeiraPalavra, Palavra segundaPalavra);
}
