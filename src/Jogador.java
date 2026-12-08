import java.util.ArrayList;
import java.util.Scanner;
public class Jogador implements Jogo{
    protected int id;
    protected char lado;
    private String origemValidada;
    private String destinoValidado;
    private Tabuleiro tabuleiroValidado;
    private int saldo = 0;
    private Tabuleiro tab;
    private Mercado mercado;
    private Scanner input;
    private Partida partida;
    private Modo modo;
    private ArrayList<Jogador> jogadores;
    private Jogador atual;
    private boolean encerrada;
    private String resultado;
    private boolean resultadoAnunciado;
    private int idJogadorT = 1;
    // T ou C: vencedor; E: empate; X: partida interrompida.
    private char resultadoPartida = 'X';


    public Jogador (int id, char lado) {
        setId(id);
        setLado(lado);
    }

    public void setLado(char lado) {
        this.lado = lado;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public char getLado() {
        return lado;
    }

    public int getSaldo() {
        return saldo;
    }

    public char getResultadoPartida() {
        return resultadoPartida;
    }

    public Jogador getAtual() {
        return this.atual;
    }

    public String pensarEstrategia(Tabuleiro tab, Scanner input) {
        origemValidada = null;
        destinoValidado = null;
        tabuleiroValidado = null;
        System.out.print("Digite a coordenada da peça que deseja mover: ");
        if (!input.hasNextLine())
            return null;
        String origem = input.nextLine().trim().toUpperCase(java.util.Locale.ROOT);

        if (!coordenadaValida(origem)) return "I0";

        int linhaOrigem = origem.charAt(1) - '1';
        int colunaOrigem = origem.charAt(0) - 'A';
        Peca peca = tab.getJogo()[linhaOrigem][colunaOrigem];

        if (peca == null || peca.getLado() != Character.toUpperCase(getLado())) {
            return "I0";
        }

        System.out.print("Digite a coordenada para onde deseja mover a peça: ");
        if (!input.hasNextLine())
            return null;
        String destino = input.nextLine().trim().toUpperCase(java.util.Locale.ROOT);

        if (!coordenadaValida(destino) || origem.equals(destino)) return "I0";

        int linhaDestino = destino.charAt(1) - '1';
        int colunaDestino = destino.charAt(0) - 'A';

        if (!jogadaLegal(tab, linhaOrigem, colunaOrigem,
                linhaDestino, colunaDestino, getLado())) {
            return "I0";
        }

        this.origemValidada = origem;
        this.destinoValidado = destino;
        this.tabuleiroValidado = tab;
        return destino;
    }

    public void receber(int quantia) {
        if (quantia > 0) {
            saldo += quantia;
        }
    }

    public boolean pagar(int quantia) {
        if (quantia < 0 || saldo < quantia) {
            return false;
        }
        saldo -= quantia;
        return true;
    }


    private boolean coordenadaValida(String coordenada) {
        return coordenada.matches("[A-H][1-8]");
    }

    private boolean caminhoLivre(Tabuleiro tab, Peca peca,
                                 int linhaOrigem, int colunaOrigem,
                                 int linhaDestino, int colunaDestino) {
        if (peca instanceof Cavalo || peca instanceof Rei)
            return true;

        int dl = linhaDestino - linhaOrigem;
        int dc = colunaDestino - colunaOrigem;

        // O peão só precisa verificar uma casa intermediária ao avançar duas.
        if (peca instanceof Peao && (dc != 0 || Math.abs(dl) != 2))
            return true;

        // Evita percorrer uma trajetória que não seja reta nem diagonal.
        if (dl != 0 && dc != 0 && Math.abs(dl) != Math.abs(dc))
            return false;

        int passoLinha = Integer.signum(dl);
        int passoColuna = Integer.signum(dc);
        int linha = linhaOrigem + passoLinha;
        int coluna = colunaOrigem + passoColuna;

        while (linha != linhaDestino || coluna != colunaDestino) {
            if (tab.getJogo()[linha][coluna] != null)
                return false;
            linha += passoLinha;
            coluna += passoColuna;
        }
        return true;
    }

    private char validarLado(char lado) {
        lado = Character.toUpperCase(lado);
        if (lado != 'T' && lado != 'C') {
            throw new IllegalArgumentException("Lado inválido: " + lado);
        }
        return lado;
    }

    public boolean aplicarEstrategia(Tabuleiro tab, String destino, Mercado mercado, Scanner input, Partida partida) {
        if (origemValidada == null || tab != tabuleiroValidado || !destinoValidado.equals(destino))
            return false;

        int linhaOrigem = origemValidada.charAt(1) - '1';
        int colunaOrigem = origemValidada.charAt(0) - 'A';
        int linhaDestino = destino.charAt(1) - '1';
        int colunaDestino = destino.charAt(0) - 'A';

        origemValidada = null;
        destinoValidado = null;
        tabuleiroValidado = null;

        Peca[][] jogo = tab.getJogo();
        Peca peca = jogo[linhaOrigem][colunaOrigem];
        if (peca == null || !jogadaLegal(tab, linhaOrigem, colunaOrigem, linhaDestino, colunaDestino, getLado()))
            return false;

        Peca capturada = jogo[linhaDestino][colunaDestino];
        boolean ativarObjetivo = partida.deveAtivar(peca, capturada, linhaDestino);
        boolean objetivoJaAtivo = peca instanceof Peao
                && ((Peao) peca).isObjetivoAtivo();

        Peca promocao = null;
        if (peca instanceof Peao && !ativarObjetivo && !objetivoJaAtivo
                && ((peca.getLado() == 'T' && linhaDestino == 7)
                || (peca.getLado() == 'C' && linhaDestino == 0))) {
            promocao = mercado.escolherPromocao((Peao) peca, linhaDestino, colunaDestino, input);
            if (promocao == null)
                return false;

            // Nesta proposta, o kit acompanha a peça promovida.
            promocao.setKit(peca.getKit());
        }

        boolean roque = peca instanceof Rei && linhaOrigem == linhaDestino
                                            && Math.abs(colunaDestino - colunaOrigem) == 2;

        jogo[linhaOrigem][colunaOrigem] = null;
        jogo[linhaDestino][colunaDestino] = promocao != null ? promocao : peca;
        peca.setPosX(colunaDestino);
        peca.setPosY(linhaDestino);

        if (peca instanceof Peao)
            ((Peao) peca).registrarMovimento();

        else if (peca instanceof Rei)
            ((Rei) peca).registrarMovimento();

        else if (peca instanceof Torre)
            ((Torre) peca).registrarMovimento();


        if (roque) {
            boolean pequeno = colunaDestino == 6;
            int colunaTorre = pequeno ? 7 : 0;
            int destinoTorre = pequeno ? 5 : 3;
            Torre torre = (Torre) jogo[linhaOrigem][colunaTorre];
            jogo[linhaOrigem][colunaTorre] = null;
            jogo[linhaOrigem][destinoTorre] = torre;
            torre.setPosX(destinoTorre);
            torre.setPosY(linhaOrigem);
            torre.registrarMovimento();
        }

        if (capturada != null) {
            receber(25);
        }
        partida.registrarJogada(peca, capturada, linhaDestino);
        return true;
    }

    public boolean emXeque(Tabuleiro tab, char lado) {
        lado = validarLado(lado);
        Peca[][] jogo = tab.getJogo();
        int linhaRei = -1;
        int colunaRei = -1;

        // Encontra o rei do lado informado.
        for (int linha = 0; linha < 8; linha++) {
            for (int coluna = 0; coluna < 8; coluna++) {
                Peca peca = jogo[linha][coluna];
                if (peca instanceof Rei && peca.getLado() == lado) {
                    linhaRei = linha;
                    colunaRei = coluna;
                }
            }
        }

        if (linhaRei == -1) {
            throw new IllegalStateException("Rei não encontrado para o lado " + lado);
        }

        String destino = "" + (char) ('A' + colunaRei) + (char) ('1' + linhaRei);

        // Verifica quais peças adversárias atacam a casa do rei.
        for (int linha = 0; linha < 8; linha++) {
            for (int coluna = 0; coluna < 8; coluna++) {
                Peca peca = jogo[linha][coluna];
                if (peca == null || peca.getLado() == lado)
                    continue;

                if (destino.equals(peca.moverAtaque(destino))
                        && caminhoLivre(tab, peca, linha, coluna, linhaRei, colunaRei)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean jogadaLegal(Tabuleiro tab, int linhaOrigem, int colunaOrigem,
                                int linhaDestino, int colunaDestino, char lado) {
        lado = validarLado(lado);
        Peca[][] jogo = tab.getJogo();
        Peca peca = jogo[linhaOrigem][colunaOrigem];
        Peca alvo = jogo[linhaDestino][colunaDestino];

        if (peca == null || peca.getLado() != lado) return false;
        if (alvo instanceof Peao
                && ((Peao) alvo).isObjetivoAtivo()
                && peca.getKit() != TipoKit.DESARME) {
            return false;
        }

        if (linhaOrigem == linhaDestino && colunaOrigem == colunaDestino) return false;
        if (alvo != null && alvo.getLado() == lado) return false;
        // No xadrez, o rei não é capturado: a partida termina no mate.
        if (alvo instanceof Rei) return false;

        if (peca instanceof Rei && linhaOrigem == linhaDestino
                && Math.abs(colunaDestino - colunaOrigem) == 2) {
            return roqueLegal(tab, linhaOrigem, colunaOrigem,
                    linhaDestino, colunaDestino, lado);
        }

        String destino = "" + (char) ('A' + colunaDestino) + (char) ('1' + linhaDestino);
        String resultado = alvo == null ? peca.mover(destino) : peca.moverAtaque(destino);
        if (!destino.equals(resultado)) return false;
        if (!caminhoLivre(tab, peca, linhaOrigem, colunaOrigem,
                linhaDestino, colunaDestino)) return false;

        // Simula a jogada, inclusive uma possível captura.
        int posXAnterior = peca.getPosX();
        int posYAnterior = peca.getPosY();
        jogo[linhaOrigem][colunaOrigem] = null;
        jogo[linhaDestino][colunaDestino] = peca;
        peca.setPosX(colunaDestino);
        peca.setPosY(linhaDestino);

        try {
            return !emXeque(tab, lado);
        } finally {
            // Restaura tudo, mesmo se ocorrer uma exceção.
            jogo[linhaOrigem][colunaOrigem] = peca;
            jogo[linhaDestino][colunaDestino] = alvo;
            peca.setPosX(posXAnterior);
            peca.setPosY(posYAnterior);
        }
    }

    public boolean temJogadaLegal(Tabuleiro tab, char lado) {
        lado = validarLado(lado);
        Peca[][] jogo = tab.getJogo();
        for (int linha = 0; linha < 8; linha++) {
            for (int coluna = 0; coluna < 8; coluna++) {
                Peca peca = jogo[linha][coluna];
                if (peca == null || peca.getLado() != lado)
                    continue;

                for (int destinoLinha = 0; destinoLinha < 8; destinoLinha++) {
                    for (int destinoColuna = 0; destinoColuna < 8; destinoColuna++) {
                        if (jogadaLegal(tab, linha, coluna, destinoLinha, destinoColuna, lado)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public boolean emXequeMate(Tabuleiro tab, char lado) {
        return emXeque(tab, lado) && !temJogadaLegal(tab, lado);
    }
    private boolean roqueLegal(Tabuleiro tab, int linhaOrigem, int colunaOrigem,
                               int linhaDestino, int colunaDestino, char lado) {
        Peca[][] jogo = tab.getJogo();
        int linhaInicial = lado == 'T' ? 0 : 7;

        if (linhaOrigem != linhaInicial || linhaDestino != linhaInicial
                || colunaOrigem != 4
                || (colunaDestino != 2 && colunaDestino != 6)) {
            return false;
        }

        Rei rei = (Rei) jogo[linhaOrigem][colunaOrigem];
        if (!rei.isPrimeiro()) return false;

        boolean pequeno = colunaDestino == 6;
        int colunaTorre = pequeno ? 7 : 0;
        int destinoTorre = pequeno ? 5 : 3;
        Peca pecaTorre = jogo[linhaInicial][colunaTorre];

        if (!(pecaTorre instanceof Torre) || pecaTorre.getLado() != lado
                || !((Torre) pecaTorre).isPrimeiro()) {
            return false;
        }

        // todas as casas entre o rei e a torre devem estar vazias.
        int passo = pequeno ? 1 : -1;
        for (int coluna = colunaOrigem + passo; coluna != colunaTorre; coluna += passo) {
            if (jogo[linhaInicial][coluna] != null) return false;
        }

        // o rei não pode estar em xeque nem passar por casa atacada.
        if (emXeque(tab, lado)) return false;
        if (!jogadaLegal(tab, linhaInicial, colunaOrigem,
                linhaInicial, colunaOrigem + passo, lado)) {
            return false;
        }

        // simula a posição final com as duas peças.
        int reiX = rei.getPosX();
        int reiY = rei.getPosY();
        int torreX = pecaTorre.getPosX();
        int torreY = pecaTorre.getPosY();

        jogo[linhaInicial][colunaOrigem] = null;
        jogo[linhaInicial][colunaTorre] = null;
        jogo[linhaInicial][colunaDestino] = rei;
        jogo[linhaInicial][destinoTorre] = pecaTorre;
        rei.setPosX(colunaDestino);
        rei.setPosY(linhaInicial);
        pecaTorre.setPosX(destinoTorre);
        pecaTorre.setPosY(linhaInicial);

        try {
            return !emXeque(tab, lado);
        } finally {
            jogo[linhaInicial][colunaOrigem] = rei;
            jogo[linhaInicial][colunaTorre] = pecaTorre;
            jogo[linhaInicial][colunaDestino] = null;
            jogo[linhaInicial][destinoTorre] = null;
            rei.setPosX(reiX);
            rei.setPosY(reiY);
            pecaTorre.setPosX(torreX);
            pecaTorre.setPosY(torreY);
        }
    }

    @Override
    public ArrayList<Jogador> iniciarJogo() {
        if (this.input == null) {
            this.input = new Scanner(System.in);
        }
        this.tab = new Tabuleiro("normal");
        this.mercado = new Mercado();
        this.encerrada = false;
        this.resultado = null;
        this.resultadoPartida = 'X';
        this.partida = null;
        this.modo = null;
        this.resultadoAnunciado = false;
        this.jogadores = new ArrayList<>();
        Jogador jogadorT = new Jogador(idJogadorT, 'T');
        Jogador jogadorC = new Jogador(3 - idJogadorT, 'C');
        this.jogadores.add(jogadorT);
        this.jogadores.add(jogadorC);
        this.atual = jogadorT;

        while (true) {
            System.out.print("Jogador T: escolha BOMBA (B) ou REFÉM (R): ");
            if (!this.input.hasNextLine()) {
                this.encerrada = true;
                this.resultado = "Entrada encerrada.";
                return this.jogadores;
            }

            String escolha = this.input.nextLine().trim()
                    .toUpperCase(java.util.Locale.ROOT);

            if (escolha.equals("B")) {
                this.modo = Modo.BOMBA;
                break;
            } else if (escolha.equals("R")) {
                this.modo = Modo.REFEM;
                break;
            }
            System.out.println("Escolha inválida.");
        }

        this.partida = new Partida(this.modo);
        return this.jogadores;
    }

    @Override
    public void jogarTurno(Jogador jogador) {
        if (this.encerrada || jogador != this.atual)
            return;

        System.out.println("\nTurno do jogador " + this.atual.getLado());
        mostrarVisao(this.tab, this.atual);

        if (this.partida.getRodadasRestantes() > 0) {
            System.out.println("Jogadas restantes de C: " + this.partida.getRodadasRestantes());
        }

        if (!oferecerKit(this.tab, this.atual, this.mercado, this.modo, this.input)) {
            this.encerrada = true;
            this.resultado = "Entrada encerrada.";
            return;
        }

        String destino = this.atual.pensarEstrategia(this.tab, this.input);
        if (destino == null) {
            this.encerrada = true;
            this.resultado = "Entrada encerrada.";
            return;
        }
        if ("I0".equals(destino)) {
            System.out.println("Jogada inválida. Tente novamente.");
            return;
        }

        if (!this.atual.aplicarEstrategia(this.tab, destino, this.mercado, this.input, this.partida)) {
            this.encerrada = true;
            this.resultado = "Jogada não aplicada; partida encerrada.";
            return;
        }
        if (this.partida.getVencedor() == 'C') {
            this.encerrada = true;
            this.resultado = "C venceu por desarme ou resgate!";
            this.resultadoPartida = 'C';
            return;
        }
        Jogador proximo;
        if (this.atual == this.jogadores.get(0))
            proximo = this.jogadores.get(1);

        else
            proximo = this.jogadores.get(0);


        boolean xeque = this.atual.emXeque(this.tab, proximo.getLado());
        boolean temJogada = temJogadaComCompra(this.tab, proximo, this.mercado);

        if (!temJogada) {
            mostrarVisao(this.tab, proximo);
            this.encerrada = true;

            if (xeque) {
                this.resultado = "Xeque-mate! Venceu o jogador " + this.atual.getLado();
                this.resultadoPartida = this.atual.getLado();
            } else {
                this.resultado = "Empate por afogamento.";
                this.resultadoPartida = 'E';
            }
            return;
        }

        if (xeque) {
            System.out.println("Xeque no jogador " + proximo.getLado() + "!");
        }

        this.partida.concluirTurno(this.atual.getLado());

        if (this.partida.getVencedor() == 'T') {
            this.encerrada = true;
            this.resultado = "T venceu: o prazo do objetivo terminou!";
            this.resultadoPartida = 'T';
            return;
        }

        this.atual = proximo;
    }

    @Override
    public boolean jogoAcabou() {
        if (this.encerrada && !this.resultadoAnunciado) {
            System.out.println(this.resultado);
            this.resultadoAnunciado = true;
        }
        return this.encerrada;
    }

    private static void mostrarVisao(Tabuleiro tab, Jogador jogador) {
        if (jogador.getLado() == 'T')
            Tabuleiro.mostrarTabT(tab);

        else
            Tabuleiro.mostrarTabC(tab);

    }
    private static boolean oferecerKit(Tabuleiro tab, Jogador jogador,
                                       Mercado mercado, Modo modo, Scanner input) {
        System.out.println("Saldo: " + jogador.getSaldo());
        while (true) {
            System.out.print("Deseja equipar uma peça? (S/N): ");
            if (!input.hasNextLine()) return false;

            String resposta = input.nextLine().trim().toUpperCase(java.util.Locale.ROOT);

            if (resposta.equals("S")) {
                break; // Continua para a escolha da peça.
            } else if (resposta.equals("N")) {
                return true; // Continua o turno sem comprar.
            } else {
                System.out.println("Resposta inválida. Digite S ou N.");
            }
        }

        System.out.print("Coordenada da peça: ");
        if (!input.hasNextLine())
            return false;

        String coordenada = input.nextLine().trim().toUpperCase(java.util.Locale.ROOT);
        if (!coordenada.matches("[A-H][1-8]")) {
            System.out.println("Coordenada inválida.");
            return true;
        }

        int linha = coordenada.charAt(1) - '1';
        int coluna = coordenada.charAt(0) - 'A';
        Peca peca = tab.getJogo()[linha][coluna];

        TipoKit kit;
        if (jogador.getLado() == 'C')
            kit = TipoKit.DESARME;

        else if (modo == Modo.BOMBA)
            kit = TipoKit.BOMBA;

        else
            kit = TipoKit.CAPTURA;


        if (mercado.comprarKit(jogador, peca, kit, modo))

            System.out.println("Kit equipado.");

        else
            System.out.println("Não foi possível equipar a peça.");

        return true;
    }

    private boolean temJogadaComCompra(Tabuleiro tab, Jogador jogador, Mercado mercado) {
        if (temJogadaLegal(tab, jogador.getLado())) return true;

        if (jogador.getLado() != 'C' || jogador.getSaldo() < mercado.getPrecoKit()) {
            return false;
        }

        Peca[][] jogo = tab.getJogo();
        for (int linha = 0; linha < 8; linha++) {
            for (int coluna = 0; coluna < 8; coluna++) {
                Peca peca = jogo[linha][coluna];
                if (peca == null || peca.getLado() != 'C'
                        || peca.getKit() != TipoKit.NENHUM) continue;

                peca.setKit(TipoKit.DESARME);
                try {
                    if (temJogadaLegal(tab, 'C')) return true;
                } finally {
                    peca.setKit(TipoKit.NENHUM);
                }
            }
        }
        return false;
    }
    public void definirJogadorT(int id) {
        if (id != 1 && id != 2) {
            throw new IllegalArgumentException("Jogador deve ser 1 ou 2.");
        }
        this.idJogadorT = id;
    }
}
