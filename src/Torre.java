public class Torre extends Peca {
    protected final char tipo = 'T';
    private int posX, posY;
    private boolean primeiro = true;
    private boolean promote = false;

    public Torre(int i, int j) {
        setPosX(j);
        setPosY(i);
    }

    public void setPosX(int posX) {
        this.posX = posX;
    }

    public void setPosY(int posY) {
        this.posY = posY;
    }

    public int getPosY() {
        return posY;
    }

    public int getPosX() {
        return posX;
    }

    public char getTipo() {
        return tipo;
    }

    public String mover(String destino) { // mover() da torre sempre altera a posição em um eixo e mantém a do outro
        if(destino.charAt(0) == this.getPosX()+65 && (destino.charAt(1) <= '8' && destino.charAt(1) >= '1'))
            return destino;
        if(destino.charAt(1) == this.getPosY()+49 && (destino.charAt(0) <= 'H' && destino.charAt(1) >= 'A'))
            return destino;
        return "I0";
    }

    public String moverAtaque(String alvo) { // a torre come peça com seu movimento padrão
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
