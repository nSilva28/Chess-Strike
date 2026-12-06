public abstract class Jogador implements Jogo{
    protected int id;

    public void setId(int id) {
        this.id = id;
    }
    public abstract void pensarEstragegia();
    public abstract void aplicarEstrategia();
}
