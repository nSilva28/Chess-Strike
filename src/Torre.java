public class Torre extends Peca {
    protected final char tipo = 'T';
    private int posX, posY;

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

    @Override
    public char getTipo() {
        return tipo;
    }

    @Override
    public String mover(String destino) { // não está implementado ainda
        return "";
    }

    @Override
    public String moverAtaque(String destino) { // a torre come peça com seu movimento padrão
        return mover(destino);
    }

    public void exibirPos() {
        // teste pra checar se as posições das peças estão sendo guardadas e impressas/retornadas corretamente.
        char posiY = (char)(getPosY()+49);
        char posiX = (char)(getPosX()+65);
        String posiCompleta = "" + posiX;
        posiCompleta += posiY;
        System.out.println(posiCompleta);
    }
}
