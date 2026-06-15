package algoritmo;

import entidades.Palavra;
import estruturas.PilhaChar;

public class Comparador {
	private final Palavra palavra1;
	private final Palavra palavra2;
	
	public Comparador(Palavra p1, Palavra p2) {
		if (p1 == null || p2 == null) {
			throw new IllegalArgumentException("As palavras comparadas nao podem ser nulas.");
		}
		this.palavra1 = p1;
		this.palavra2 = p2;
	}
	
	public boolean possuemMesmoTamanho() {
		PilhaChar p1 = new PilhaChar(palavra1);
		PilhaChar p2 = new PilhaChar(palavra2);
		
		while (!p1.isEmpty() && !p2.isEmpty()) {
			p1.pop();
			p2.pop();
		}

		return p1.isEmpty() && p2.isEmpty();
    }
}
