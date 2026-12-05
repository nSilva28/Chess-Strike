public class Dama extends Peca {
    protected final char tipo = 'D';
    private int posX, posY;


    public Dama(int i, int j) {
        setPosX(j);
        setPosY(i);
    }

    public void setPosX(int j) {
        this.posX = j;
    }

    public void setPosY(int i) {
        this.posX = i;
    }

    public int getPosX() {
        return posX;
    }

    public int getPosY() {
        return posY;
    }

    public char getTipo() {
        return tipo;
    }

    public void exibirPos() {
        char posiY = (char)(getPosY()+49);
        char posiX = (char)(getPosX()+65);
        String posiCompleta = "" + posiX;
        posiCompleta += posiY;
        System.out.println(posiCompleta);
    }

    public String mover(String destino) {
        return "";
    }

    public String moverAtaque(String alvo) {
        return mover(alvo);
    }
}
