package comparacao;

import dominio.Palavra;

public final class MedidorPorCaracteres implements MedidorDeTamanho {
	@Override
	public int medir(Palavra palavra) {
		String texto = palavra.getTexto();
		return texto.codePointCount(0, texto.length());
	}
}
