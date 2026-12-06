public class Tabuleiro {
    private Peca[][] jogo = new Peca[8][8];

    public Tabuleiro(String modo) {
        setJogo(modo);
    }

    public void setJogo(String modo) {
        if("normal".equalsIgnoreCase(modo)) { // set das peças atualmente implementadas no modo atualmente implementado
            for (int i = 0; i < 8; i++) { // set dos peoes
                jogo[1][i] = new Peao(1, i);
                jogo[6][i] = new Peao(6, i);
            }
            // set das torres
            jogo[0][0] = new Torre(0, 0);
            jogo[0][7] = new Torre(0, 7);
            jogo[7][0] = new Torre(7, 0);
            jogo[7][7] = new Torre(0, 0);
            // set dos bispos
            jogo[0][2] = new Bispo(0, 2);
            jogo[0][5] = new Bispo(0, 5);
            jogo[7][2] = new Bispo(7, 2);
            jogo[7][5] = new Bispo(7, 5);
            // set dos cavalos
            jogo[0][1] = new Cavalo(0, 1);
            jogo[0][6] = new Cavalo(0, 6);
            jogo[7][1] = new Cavalo(7, 1);
            jogo[7][6] = new Cavalo(7, 6);

        }
    }

    public Peca[][] getJogo() {
        return jogo;
    }

    public static void mostrarTab(Tabuleiro tab) {

        for(int i = 0; i < 8; i++) {

            for(int j = 0; j < 8; j++) {
                System.out.printf("|");
                if(tab.getJogo()[i][j] == null)
                    System.out.printf(" |");
                else
                    System.out.printf("%c|", tab.getJogo()[i][j].getTipo());
            }
            System.out.printf("\n");
        }
        System.out.printf("\n");
    }

}
