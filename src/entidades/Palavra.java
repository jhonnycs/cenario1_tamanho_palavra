package entidades;

public class Palavra {
    private final String texto;

    public Palavra(String texto) {
        if (texto == null) {
            throw new IllegalArgumentException("A palavra nao pode ser nula.");
        }

        this.texto = texto;
    }
    
    public String getTexto() {
        return texto;
    }
}
