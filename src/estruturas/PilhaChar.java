package estruturas;

import entidades.Palavra;

public class PilhaChar {
    private Node topo;

    public PilhaChar() {
    	topo = null;
    }
    
    public PilhaChar(String texto) {
    	this();

    	if (texto == null) {
    		throw new IllegalArgumentException("O texto da pilha nao pode ser nulo.");
    	}

    	for (char c: texto.toCharArray()) {
    		push(c);
    	}
    }
    
    public PilhaChar(Palavra p) {
    	this(p.getTexto());
    }

    public void push(char c) {
    	Node novoTopo = new Node();
    	novoTopo.setValor(c);
    	novoTopo.setProximo(topo);
    	topo = novoTopo;
    }

    public char pop() {
    	if (isEmpty()) {
            throw new RuntimeException("Pilha vazia!");
        }
    	
        char valor = topo.getValor();
        topo = topo.getProximo();
        return valor;
    }

    public char peek() {
        if (isEmpty()) {
            throw new RuntimeException("Pilha vazia!");
        }

        return topo.getValor();
    }

    public boolean isEmpty() {
        return topo == null;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        
        Node atual = topo;
        
        while (atual != null) {
            sb.append(atual.getValor());
            atual = atual.getProximo();
        }
        return sb.toString();
    }
}
