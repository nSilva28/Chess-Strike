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
        // verificação do movimento do cavalo, que consiste de 2 unidades em um eixo e 1 unidade no outro.
        if(destino.charAt(0) == this.getPosX()+67 || destino.charAt(0) == this.getPosX()+63) {
            if(destino.charAt(1) == this.getPosY()+50 || destino.charAt(1) == this.getPosY()+48)
                return destino;
        }
        if(destino.charAt(1) == this.getPosY()+51 || destino.charAt(1) == this.getPosY()+47) {
            if(destino.charAt(0) == this.getPosX()+66 || destino.charAt(0) == this.getPosX()+64)
                return destino;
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
