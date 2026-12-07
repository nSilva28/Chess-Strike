public class Dama extends Peca {
    private final char tipo = 'D';

    public Dama(int i, int j, char lado) {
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
        boolean retaOuDiagonal = dx == 0 || dy == 0 || Math.abs(dx) == Math.abs(dy);
        return (dx != 0 || dy != 0) && retaOuDiagonal ? destino : "I0";
    }

    public String moverAtaque(String alvo) {
        return mover(alvo);
    }
}
