public class Bispo extends Peca {
    protected final char tipo = 'B';
    private int posX, posY;

    public Bispo(int i, int j) {
        setPosX(j);
        setPosY(i);
    }

    public void setPosX(int posX) {
        this.posX = posX;
    }

    public void setPosY(int posY) {
        this.posY = posY;
    }

    public char getTipo() {
        return this.tipo;
    }

    public int getPosX() {
        return this.posX;
    }

    public int getPosY() {
        return posY;
    }

    public String mover(String destino) {
        if((destino.charAt(0) >= 'A' && destino.charAt(0) <= 'H') &&
           (destino.charAt(1) >= '1' && destino.charAt(1) <= '8')) {
            char primeiro = destino.charAt(0);
            char segundo = destino.charAt(1);
            int diffDestino = (int) primeiro - (int) segundo;
            int diffReal = (this.getPosX()+65) - (this.getPosY()+49);

            // essa comparação vale para quando o bispo se move para direita/cima, e esquerda/baixo. ou seja, mantendo a
            // diferença entre as coordenadas
            if (diffDestino == diffReal)
                return destino;

            int diffX = (int)primeiro - (this.getPosX()+65); // 65 - 66 = -1
            int diffY = (int)segundo - (this.getPosY()+49); // 50 - 49 = 1
            int soma = diffX + diffY; // -1 + 1 = 0

            // essa comparação vale para quando o bispo se move para a esquerda e para cima ou para a direita e para ba-
            // ixo, aumentando n no y e diminuindo n no x, ou aumentando n no x e diminuindo n no y, sendo assim a soma
            // da 0
            if(soma == 0)
                return destino;

            return "I0";
        }
        return "I0";
    }

    public String moverAtaque(String alvo) {
        return mover(alvo);
    }

    public void exibirPos() {
        char posiY = (char)(getPosY()+49);
        char posiX = (char)(getPosX()+65);
        String posiCompleta = "" + posiX;
        posiCompleta += posiY;
        System.out.println(posiCompleta);
    }
}
