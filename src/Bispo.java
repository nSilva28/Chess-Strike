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
        return "";
    }

    public String moverAtaque(String alvo) {
        return "";
    }

    public void exibirPos() {
        char posiY = (char)(getPosY()+49);
        char posiX = (char)(getPosX()+65);
        String posiCompleta = "" + posiX;
        posiCompleta += posiY;
        System.out.println(posiCompleta);
    }
}
