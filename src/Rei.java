public class Rei extends Peca{
    private final char tipo = 'R';
    private int posX, posY;
    private boolean primeiro = true;


    public Rei(int i, int j, char lado) {
        super(i, j, lado);
    }

    public char getTipo() {
        return tipo;
    }

    public String mover(String destino) {
        if (destino == null || !destino.matches("[A-H][1-8]"))
            return "I0";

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

        return "I0";
    }

    public String moverAtaque(String alvo) {
        return mover(alvo);
    }

    public boolean isPrimeiro() {
        return this.primeiro;
    }

    public void registrarMovimento() {
        this.primeiro = false;
    }
}

