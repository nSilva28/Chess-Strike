public abstract class Peca {
    protected char lado;
    protected int posX, posY;
    protected boolean check;
    private TipoKit kit = TipoKit.NENHUM;


    public Peca(int i, int j, char lado){
        setPosX(j);
        setPosY(i);
        setLado(lado);
    }

    public void setKit(TipoKit kit) {
        this.kit = kit;
    }

    public void setPosX(int i) {
        this.posX = i;
    }

    public void setPosY(int j) {
        this.posY = j;
    }

    public void setLado(char lado) {
        if(lado == 'T' || lado == 't')
            this.lado = 'T';

        if(lado == 'C' || lado == 'c')
            this.lado = 'C';
    }

    public TipoKit getKit() {
        return kit;
    }

    public int getPosX() {
        return posX;
    }
    public int getPosY() {
        return posY;
    }
    public abstract char getTipo();
    public char getLado() {
        return this.lado;
    }
    public abstract String mover(String destino);
    public abstract String moverAtaque(String destino);
    public void exibirPos() {
        char posiY = (char)(getPosY()+49);
        char posiX = (char)(getPosX()+65);
        String posiCompleta = "" + posiX;
        posiCompleta += posiY;
        System.out.println(posiCompleta);
    }
}
