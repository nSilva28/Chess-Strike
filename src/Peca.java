public abstract class Peca {
    protected char tipo;
    protected char lado;
    protected boolean check;

    public abstract String mover(String destino);
    public abstract String moverAtaque(String destino);
    public abstract char getTipo();
    public abstract void exibirPos(); // exibe posição da peça
}
