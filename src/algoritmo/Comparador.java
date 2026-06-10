package algoritmo;

import entidades.Palavra;
import estruturas.PilhaChar;

public class Comparador {
	private Palavra palavra1;
	private Palavra palavra2;
	
	public Comparador(Palavra p1, Palavra p2) {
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
		boolean ambasPilhasVazias = p1.isEmpty() && p2.isEmpty();
        return ambasPilhasVazias;
    }
}
