import java.util.ArrayList;
public interface Jogo {
    public ArrayList<Jogador> iniciarJogo();
    public static int criarNumAleatorio() { // gera um inteiro de 0 a 100
        return (int)(Math.random() * 100);
    }
    public void jogarTurno(Jogador jogador);
    public boolean jogoAcabou();
}
