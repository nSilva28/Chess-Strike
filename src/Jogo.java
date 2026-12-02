import java.util.ArrayList;
public interface Jogo {
    public ArrayList<Jogador> iniciarJogo();
    public static int criarNumAleatorio() {
        return (int)(Math.random() * 100);
    }
    public void jogarTurno(Jogador jogador);
    public boolean jogoAcabou();
}
