public class Tabuleiro {
    private Peca[][] jogo = new Peca[9][9];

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
            // set das damas
            jogo[0][3] = new Dama(0, 3);
            jogo[7][3] = new Dama(7, 3);
            // set dos reis
            jogo[0][4] = new Rei(0, 4);
            jogo[7][4] = new Rei(7, 4);
        }
    }

    public Peca[][] getJogo() {
        return jogo;
    }

    public static void mostrarTab(Tabuleiro tab) {
        char coluna = 'A';
        for(int i = 0; i < 9; i++) {
            for(int j = 0; j < 9; j++) {
                if(tab.getJogo()[i][j] == null){

                    if(i == 8 && j == 8){
                        System.out.print("|");
                    }
                    else if(j == 8){
                        System.out.printf("| \u001B[32m%d\u001B[0m |", i + 1);
                    }
                    else if(i == 8){
                        System.out.printf("| \u001B[32m%c\u001B[0m ", coluna + j);
                    }
                    else{
                        System.out.print("|   ");
                    }
                }
                else{
                    if(j == 8){
                        System.out.printf("| \u001B[34m%c\u001B[0m |", tab.getJogo()[i][j].getTipo());
                    }else{
                        System.out.printf("| \u001B[34m%c\u001B[0m ", tab.getJogo()[i][j].getTipo());
                    }
                }

            }
            System.out.println();
        }
        System.out.println();
    }

}
