public class Cavalo extends Peca {
    private final char tipo = 'C';


    public Cavalo(int i, int j, char lado) {
        super(i, j, lado);
    }


    public char getTipo() {
        return tipo;
    }

    public String mover(String destino) {
        if (destino == null || !destino.matches("[A-H][1-8]"))
            return "I0";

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

}
