public class Cavalo extends Peca {
    protected final char tipo = 'C';
    private int posX, posY;

    public Cavalo(int i, int j) {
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

    public String mover(String destino) {
        return "";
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
