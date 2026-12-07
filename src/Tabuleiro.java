public class Tabuleiro {
    private Peca[][] jogo = new Peca[9][9];
    public static final String RESET = "\u001B[0m";
    public static final String VERDE = "\u001B[32m";
    public static final String AMARELO = "\u001B[33m";
    public static final String AZUL = "\u001B[34m";
    public static final String FUNDO_BRANCO = "\u001B[47m";

    public Tabuleiro(String modo) {
        setJogo(modo);
    }

    public void setJogo(String modo) {
        if("normal".equalsIgnoreCase(modo)) { // set das peças atualmente implementadas no modo atualmente implementado
            for (int i = 0; i < 8; i++) { // set dos peoes
                jogo[1][i] = new Peao(1, i, 't');
                jogo[6][i] = new Peao(6, i, 'c');
            }
            // set das torres
            jogo[0][0] = new Torre(0, 0, 't');
            jogo[0][7] = new Torre(0, 7, 't');
            jogo[7][0] = new Torre(7, 0, 'c');
            jogo[7][7] = new Torre(7, 7, 'c');
            // set dos bispos
            jogo[0][2] = new Bispo(0, 2, 't');
            jogo[0][5] = new Bispo(0, 5, 't');
            jogo[7][2] = new Bispo(7, 2, 'c');
            jogo[7][5] = new Bispo(7, 5, 'c');
            // set dos cavalos
            jogo[0][1] = new Cavalo(0, 1, 't');
            jogo[0][6] = new Cavalo(0, 6, 't');
            jogo[7][1] = new Cavalo(7, 1, 'c');
            jogo[7][6] = new Cavalo(7, 6, 'c');
            // set das damas
            jogo[0][3] = new Dama(0, 3, 't');
            jogo[7][3] = new Dama(7, 3, 'c');
            // set dos reis
            jogo[0][4] = new Rei(0, 4, 't');
            jogo[7][4] = new Rei(7, 4, 'c');
        }
    }

    public Peca[][] getJogo() {
        return jogo;
    }

    public static void mostrarTabT(Tabuleiro tab) {
        char coluna = 'A';
        int linha = 8;
        for(int i = 0; i < 9; i++) {
            System.out.println("---------------------------------");
            for(int j = 0; j < 9; j++) {
                int linhaMatriz;
                int colunaMatriz = j;
                if (i == 8)
                    linhaMatriz = 8;

                else
                    linhaMatriz = 7 - i;

                if(tab.getJogo()[linhaMatriz][colunaMatriz] == null) {

                    if(i == 8 && j == 8) {
                        System.out.print(" ");
                    }
                    else if(j == 8){
                        System.out.printf("| %s%d%s ", VERDE, linha, RESET);
                        linha--;
                    }
                    else if(i == 8){
                        System.out.printf("  %s%c%s ", VERDE, coluna + j, RESET);
                    }
                    else{
                        if(i % 2 != 0) {
                            if(j % 2 != 0)
                                System.out.printf("|%s   %s", FUNDO_BRANCO, RESET);

                            else
                                System.out.print("|   ");

                        }
                        else{
                            if(j % 2 == 0)
                                System.out.printf("|%s   %s", FUNDO_BRANCO, RESET);

                            else
                                System.out.print("|   ");

                        }
                    }
                }
                else{
                    if(i % 2 != 0) {
                        if(j % 2 != 0) {
                            if(tab.getJogo()[linhaMatriz][colunaMatriz].getLado() == 'T') {
                                System.out.printf("|%s %c %s", AMARELO + FUNDO_BRANCO,
                                tab.getJogo()[linhaMatriz][colunaMatriz].getTipo(), RESET);
                            }
                            else
                                System.out.printf("|%s %c %s", AZUL + FUNDO_BRANCO, tab.getJogo()[linhaMatriz][colunaMatriz].getTipo(), RESET);
                        }
                        else {
                            if(j == 8) {
                                if(tab.getJogo()[linhaMatriz][colunaMatriz].getLado() == 'T')
                                    System.out.printf("| %s%c%s |", AMARELO, tab.getJogo()[linhaMatriz][colunaMatriz].getTipo(), RESET);
                                else
                                    System.out.printf("| %s%c%s |", AZUL, tab.getJogo()[linhaMatriz][colunaMatriz].getTipo(), RESET);
                            }
                            else {
                                if(tab.getJogo()[linhaMatriz][colunaMatriz].getLado() == 'T')
                                    System.out.printf("|%s %c %s", AMARELO, tab.getJogo()[linhaMatriz][colunaMatriz].getTipo(), RESET);
                                else
                                    System.out.printf("|%s %c %s", AZUL, tab.getJogo()[linhaMatriz][colunaMatriz].getTipo(), RESET);
                            }
                        }

                    }
                    else {
                        if(j == 8){
                            if(tab.getJogo()[linhaMatriz][colunaMatriz].getLado() == 'T')
                                System.out.printf("| %s%c%s |", AMARELO, tab.getJogo()[linhaMatriz][colunaMatriz].getTipo(), RESET);

                            else
                                System.out.printf("| %s%c%s |", AZUL, tab.getJogo()[linhaMatriz][colunaMatriz].getTipo(), RESET);
                        }else {
                            if(j % 2 == 0) {
                                if(tab.getJogo()[linhaMatriz][colunaMatriz].getLado() == 'T')
                                    System.out.printf("|%s %c %s", AMARELO + FUNDO_BRANCO, tab.getJogo()[linhaMatriz][colunaMatriz].getTipo(), RESET);

                                else
                                    System.out.printf("|%s %c %s", AZUL + FUNDO_BRANCO, tab.getJogo()[linhaMatriz][colunaMatriz].getTipo(), RESET);
                            }
                            else {
                                if(tab.getJogo()[linhaMatriz][colunaMatriz].getLado() == 'T')
                                    System.out.printf("|%s %c %s", AMARELO, tab.getJogo()[linhaMatriz][colunaMatriz].getTipo(), RESET);
                                else
                                    System.out.printf("|%s %c %s", AZUL, tab.getJogo()[linhaMatriz][colunaMatriz].getTipo(), RESET);
                            }
                        }
                    }
                }
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void mostrarTabC(Tabuleiro tab) {
        char coluna = 'H';
        int linha = 1;
        for(int i = 0; i < 9; i++) {
            System.out.println("---------------------------------");
            for(int j = 0; j < 9; j++) {
                int linhaMatriz = i;
                int colunaMatriz;
                if (j == 8)
                    colunaMatriz = 8;
                else
                    colunaMatriz = 7 - j;
                if(tab.getJogo()[linhaMatriz][colunaMatriz] == null){

                    if(i == 8 && j == 8){
                        System.out.print(" ");
                    }
                    else if(j == 8){
                        System.out.printf("| %s%d%s ", VERDE, linha, RESET);
                        linha++;
                    }
                    else if(i == 8){
                        System.out.printf("  %s%c%s ", VERDE, coluna, RESET);
                        coluna--;
                    }
                    else{
                        if(i % 2 != 0){
                            if(j % 2 != 0){
                                System.out.printf("|%s   %s", FUNDO_BRANCO, RESET);
                            } else{
                                System.out.print("|   ");
                            }
                        } else{
                            if(j % 2 == 0){
                                System.out.printf("|%s   %s", FUNDO_BRANCO, RESET);
                            } else{
                                System.out.print("|   ");
                            }
                        }
                    }
                }
                else{
                    if(i % 2 != 0){
                        if(j % 2 != 0){
                            if(tab.getJogo()[linhaMatriz][colunaMatriz].getLado() == 'T'){
                                System.out.printf("|%s %c %s", AMARELO + FUNDO_BRANCO, tab.getJogo()[linhaMatriz][colunaMatriz].getTipo(), RESET);
                            }
                            else
                                System.out.printf("|%s %c %s", AZUL + FUNDO_BRANCO, tab.getJogo()[linhaMatriz][colunaMatriz].getTipo(), RESET);
                        }
                        else{
                            if(j == 8) {
                                if(tab.getJogo()[linhaMatriz][colunaMatriz].getLado() == 'T')
                                    System.out.printf("| %s%c%s |", AMARELO, tab.getJogo()[linhaMatriz][colunaMatriz].getTipo(), RESET);
                                else
                                    System.out.printf("| %s%c%s |", AZUL, tab.getJogo()[linhaMatriz][colunaMatriz].getTipo(), RESET);
                            }
                            else{
                                if(tab.getJogo()[linhaMatriz][colunaMatriz].getLado() == 'T')
                                    System.out.printf("|%s %c %s", AMARELO, tab.getJogo()[linhaMatriz][colunaMatriz].getTipo(), RESET);
                                else
                                    System.out.printf("|%s %c %s", AZUL, tab.getJogo()[linhaMatriz][colunaMatriz].getTipo(), RESET);
                            }
                        }

                    } else{
                        if(j == 8){
                            if(tab.getJogo()[linhaMatriz][colunaMatriz].getLado() == 'T')
                                System.out.printf("| %s%c%s |", AMARELO, tab.getJogo()[linhaMatriz][colunaMatriz].getTipo(), RESET);

                            else
                                System.out.printf("| %s%c%s |", AZUL, tab.getJogo()[linhaMatriz][colunaMatriz].getTipo(), RESET);
                        }else{
                            if(j % 2 == 0){
                                if(tab.getJogo()[linhaMatriz][colunaMatriz].getLado() == 'T')
                                    System.out.printf("|%s %c %s", AMARELO + FUNDO_BRANCO, tab.getJogo()[linhaMatriz][colunaMatriz].getTipo(), RESET);

                                else
                                    System.out.printf("|%s %c %s", AZUL + FUNDO_BRANCO, tab.getJogo()[linhaMatriz][colunaMatriz].getTipo(), RESET);
                            }else{
                                if(tab.getJogo()[linhaMatriz][colunaMatriz].getLado() == 'T')
                                    System.out.printf("|%s %c %s", AMARELO, tab.getJogo()[linhaMatriz][colunaMatriz].getTipo(), RESET);
                                else
                                    System.out.printf("|%s %c %s", AZUL, tab.getJogo()[linhaMatriz][colunaMatriz].getTipo(), RESET);
                            }
                        }
                    }
                }
            }
            System.out.println();
        }
        System.out.println();
    }

    private static void mostrarVisao(Tabuleiro tab, Jogador jogador) {
        if (jogador.getLado() == 'T')
            Tabuleiro.mostrarTabT(tab);

        else
            Tabuleiro.mostrarTabC(tab);

    }
}
