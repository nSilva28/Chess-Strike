public class Rei extends Peca{
    protected final char tipo = 'R';
    private int posX, posY;
    private boolean primeiro = true;


    public Rei(int i, int j) {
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

    public boolean emCheque(String pos) {
        boolean emCheque = false;
        // implementar a checagem
        return emCheque;
    }

    public String mover(String destino) {
        if(destino.charAt(0) == this.getPosX()+66 || destino.charAt(0) == this.getPosX()+64) {
            if(destino.charAt(1) == this.getPosY()+49)
                return destino;
            if(destino.charAt(1) == this.getPosY()+50 || destino.charAt(1) == this.getPosY()+48)
                return destino;
        }
        if(destino.charAt(1) == this.getPosY()+50 || destino.charAt(1) == this.getPosY()+48) {
            if(destino.charAt(0) == this.getPosX()+65)
                return destino;
            if(destino.charAt(0) == this.getPosX()+66 || destino.charAt(0) == this.getPosX()+64)
                return destino;
        }

        return "";
    }

    public String moverAtaque(String alvo) {
        return mover(alvo);
    }
}

