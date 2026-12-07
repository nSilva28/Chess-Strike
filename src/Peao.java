public class Peao extends Peca {
    private final char tipo = 'P';
    private boolean primeiro = true;
    private boolean objetivoAtivo = false;
    public Peao(int i, int j, char lado) {
        super(i, j, lado);
    }

    public char getTipo() {
        return this.tipo;
    }


    public String mover(String destino) {
        if (destino == null || !destino.matches("[A-H][1-8]"))
            return "I0";

        if (objetivoAtivo)
            return moverComoRei(destino);

        int coluna = destino.charAt(0) - 'A';
        int linha = destino.charAt(1) - '1';
        int direcao = getLado() == 'T' ? 1 : -1;
        int linhaInicial = getLado() == 'T' ? 1 : 6;
        int avanco = linha - getPosY();

        if (coluna != getPosX())
            return "I0";
        if (avanco == direcao)
            return destino;
        if (primeiro && getPosY() == linhaInicial && avanco == 2 * direcao)
            return destino;
        return "I0";
    }


    public String moverAtaque(String alvo) {
        if (alvo == null || !alvo.matches("[A-H][1-8]"))
            return "I0";

        if (objetivoAtivo) return moverComoRei(alvo);

        int coluna = alvo.charAt(0) - 'A';
        int linha = alvo.charAt(1) - '1';
        int direcao = getLado() == 'T' ? 1 : -1; // diferenciação do movimento baseada na orientação do peão

        if (Math.abs(coluna - getPosX()) == 1 && linha - getPosY() == direcao) {
            return alvo;
        }
        return "I0";
    }

    public void registrarMovimento() {
        primeiro = false;
    }

    public boolean isObjetivoAtivo() {
        return objetivoAtivo;
    }

    public void ativarObjetivo() {
        objetivoAtivo = true;
    }

    private String moverComoRei(String destino) {
        int coluna = destino.charAt(0) - 'A';
        int linha = destino.charAt(1) - '1';
        int dx = Math.abs(coluna - getPosX());
        int dy = Math.abs(linha - getPosY());

        if (dx <= 1 && dy <= 1 && (dx != 0 || dy != 0)) {
            return destino;
        }
        return "I0";
    }
}
