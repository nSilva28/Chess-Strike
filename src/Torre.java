public class Torre extends Peca {
    private final char tipo = 'T';
    private boolean primeiro = true;
    private boolean promote = false;

    public Torre(int i, int j, char lado) {
        super(i, j, lado);
    }

    public char getTipo() {
        return tipo;
    }

    public String mover(String destino) {
        if (destino == null || !destino.matches("[A-H][1-8]"))
            return "I0";

        int dx = destino.charAt(0) - 'A' - getPosX();
        int dy = destino.charAt(1) - '1' - getPosY();
        return (dx != 0 || dy != 0) && (dx == 0 || dy == 0) ? destino : "I0";
    }

    public String moverAtaque(String alvo) { // a torre come peça com seu movimento padrão
        return mover(alvo);
    }

    public boolean isPrimeiro() {
        return primeiro;
    }

    public void registrarMovimento() {
        primeiro = false;
    }

}
