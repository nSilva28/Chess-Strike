public class Main {
    public static void main(String[] args) {
        // Este objeto coordena a partida; não é um dos jogadores reais.
        Jogador controlador = new Jogador(0, 'T'); controlador.iniciarJogo();
        while (!controlador.jogoAcabou()) {
            controlador.jogarTurno(controlador.getAtual());
        }
    }
}