public class Partida {
    private final Modo modo;
    private Peao portadorObjetivo;
    private int rodadasRestantes;
    private char vencedor = '\0';

    public Partida(Modo modo) {
        this.modo = modo;
    }

    public char getVencedor() {
        return vencedor;
    }

    public int getRodadasRestantes() {
        return rodadasRestantes;
    }

    public boolean deveAtivar(Peca peca, Peca capturada, int linhaDestino) {
        if (portadorObjetivo != null || !(peca instanceof Peao)
                || peca.getLado() != 'T') {
            return false;
        }

        if (modo == Modo.BOMBA) {
            return peca.getKit() == TipoKit.BOMBA && linhaDestino == 7;
        }

        return modo == Modo.REFEM
                && peca.getKit() == TipoKit.CAPTURA
                && capturada instanceof Dama
                && capturada.getLado() == 'C';
    }

    public void registrarJogada(Peca peca, Peca capturada, int linhaDestino) {
        if (vencedor != '\0') return;

        if (peca.getLado() == 'C' && capturada == portadorObjetivo
                && portadorObjetivo != null
                && peca.getKit() == TipoKit.DESARME) {
            vencedor = 'C';
            return;
        }

        if (deveAtivar(peca, capturada, linhaDestino)) {
            portadorObjetivo = (Peao) peca;
            portadorObjetivo.ativarObjetivo();
            rodadasRestantes = 5;
        }
    }

    public void concluirTurno(char lado) {
        if (vencedor == '\0' && portadorObjetivo != null && lado == 'C') {
            rodadasRestantes--;
            if (rodadasRestantes == 0) {
                vencedor = 'T';
            }
        }
    }

    public static void mostrarRegras() {
        System.out.println("=== REGRAS ===");
        System.out.println("Digite origem e destino separadamente, como A2 e A4.");
        System.out.println("As coordenadas vão de A1 a H8, nas duas visões.");
        System.out.println("T joga primeiro e escolhe o modo da partida.");
        System.out.println("A definição de lado é feita de maneira aleatória.");
        System.out.println("Uma jogada inválida não passa o turno.");
        System.out.println("Cada captura rende 25 ao jogador que capturou.");
        System.out.println("Antes de jogar, é possível equipar uma peça sem gastar o turno.");
        System.out.println("T equipa gratuitamente um peão com o kit do modo.");
        System.out.println("C paga 300 para equipar uma peça com kit de desarme/resgate.");
        System.out.println("Bomba: o peão de T planta a bomba ao chegar à linha 8.");
        System.out.println("Refém: o peão equipado captura uma dama de C.");
        System.out.println("Após ativar o objetivo, o peão move uma casa em qualquer direção.");
        System.out.println("Somente uma peça de C com kit pode capturar o portador ativo.");
        System.out.println("C tem cinco jogadas válidas para capturá-lo; se conseguir, vence.");
        System.out.println("Se o prazo terminar, T vence. Xeque-mate também encerra a partida.");
        System.out.println("Afogamento é empate. Não há en passant.");
        System.out.println("Na série: vitória vale 1 ponto e empate vale 0,5.");
        System.out.println();
    }

    public static void jogarMelhorDeTres() {
        Jogador controlador = new Jogador(0, 'T');
        double pontos1 = 0;
        double pontos2 = 0;

        for (int numeroPartida = 1; numeroPartida <= 3; numeroPartida++) {
            // criarNumAleatorio() retorna de 0 a 99: 50 valores para cada jogador.
            int sorteio = Jogo.criarNumAleatorio();
            int idT;
            if (sorteio < 50) {
                idT = 1;
            } else {
                idT = 2;
            }
            int idC = 3 - idT;

            System.out.println("\n=== Partida " + numeroPartida + " ===");
            System.out.println("Jogador " + idT + " é T e escolhe o modo.");
            System.out.println("Jogador " + idC + " é C.");
            controlador.definirJogadorT(idT);
            controlador.iniciarJogo();

            while (!controlador.jogoAcabou()) {
                controlador.jogarTurno(controlador.getAtual());
            }

            char resultado = controlador.getResultadoPartida();
            if (resultado == 'X') {
                System.out.println("Série interrompida; partida não contabilizada.");
                return;
            }

            if (resultado == 'E') {
                pontos1 += 0.5;
                pontos2 += 0.5;
            } else {
                int vencedor;
                if (resultado == 'T') {
                    vencedor = idT;
                } else if (resultado == 'C') {
                    vencedor = idC;
                } else {
                    throw new IllegalStateException("Resultado desconhecido: " + resultado);
                }

                if (vencedor == 1) {
                    pontos1 += 1;
                } else {
                    pontos2 += 1;
                }
            }

            System.out.println("Placar: jogador 1 = " + pontos1 + " | jogador 2 = " + pontos2);

            int restantes = 3 - numeroPartida;
            if (pontos1 > pontos2 + restantes || pontos2 > pontos1 + restantes)
                break; // O outro jogador não consegue mais alcançar o placar.

        }

        if (pontos1 > pontos2)
            System.out.println("Jogador 1 venceu a série!");

        else if (pontos2 > pontos1)
            System.out.println("Jogador 2 venceu a série!");

        else
            System.out.println("A série terminou empatada.");

    }





}