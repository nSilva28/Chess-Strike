public class Peao extends Peca {
    protected final char tipo = 'P';
    private int posX, posY;
    private boolean primeiro = true;
    public Peao(int i, int j) {
        setPosX(j);
        setPosY(i);
    }

    public void setPosX(int i) {
        this.posX = i;
    }

    public void setPosY(int j) {
        this.posY = j;
    }

    public int getPosX() {
        return posX;
    }

    public int getPosY() {
        return posY;
    }

    public char getTipo() {
        return this.tipo;
    }

    public String mover(String destino) {
        // mover implementado para movimentos que não sejam o primeiro do peão, ou seja 1 unidade.
        // ALTERAR AO CRIAR DIFERENCIAÇÃO ENTRE BRANCAS E PRETAS!!!
        if(!this.primeiro) {
            char newPosiY = (char) (getPosY() + 50);
            char newPosiX = (char) (getPosX() + 65);
            String posiNova = "" + newPosiX + newPosiY;
            if (posiNova.equals(destino))
                return destino;
            return "I0";
        }
        // mover implementado para o primeiro movimento do peao, permitindo 1 ou 2 unidades.
        char newPosiY = (char) (getPosY() + 50);
        char newPosiX = (char) (getPosX() + 65);
        String posiNova = "" + newPosiX + newPosiY;
        newPosiY += 1;
        String posiNova2 = "" + newPosiX + newPosiY;
        if (posiNova.equals(destino))
            return destino;
        if (posiNova2.equals(destino))
            return destino;
        return "I0";
    }

    public void exibirPos() {
        // método para exibir a posição atual da peça.
        char posiY = (char)(getPosY()+49);
        char posiX = (char)(getPosX()+65);
        String posiCompleta = "" + posiX;
        posiCompleta += posiY;
        System.out.println(posiCompleta);
    }

    public String moverAtaque(String alvo) {
        return "";
    }
}
