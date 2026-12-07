import java.util.Scanner;

public class Main {
    public static void main(String[] args) { // teste basico do set de algumas peças
        Scanner input = new Scanner(System.in);
        Tabuleiro tab = new Tabuleiro(input.nextLine());
        Tabuleiro.mostrarTabT(tab);
        Tabuleiro.mostrarTabC(tab);
        tab.getJogo()[1][2].exibirPos();
        System.out.println(tab.getJogo()[1][2].mover("C3"));
        System.out.println(tab.getJogo()[0][0].getTipo());
        tab.getJogo()[0][4].exibirPos();
        System.out.println(tab.getJogo()[0][0].mover("A5"));
        tab.getJogo()[0][0].exibirPos();
        System.out.println(tab.getJogo()[0][1].mover("C3"));
    }
}