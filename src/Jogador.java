import java.util.ArrayList;
import java.util.Scanner;
public class Jogador implements Jogo{
    protected int id;
    protected char lado;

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


    public String pensarEstragegia(Tabuleiro tab, Scanner input) {
        System.out.print("Digite a coordenada da peça que deseja mover: ");
        if (!input.hasNextLine())
            return "I0";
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
            return "I0";
        String destino = input.nextLine().trim().toUpperCase(java.util.Locale.ROOT);

        if (!coordenadaValida(destino) || origem.equals(destino)) return "I0";

        int linhaDestino = destino.charAt(1) - '1';
        int colunaDestino = destino.charAt(0) - 'A';
        Peca alvo = tab.getJogo()[linhaDestino][colunaDestino];

        if (alvo != null && alvo.getLado() == peca.getLado()) return "I0";

        String resultado = alvo == null ? peca.mover(destino) : peca.moverAtaque(destino);

        if (!destino.equals(resultado)) return "I0";

        if (!caminhoLivre(tab, peca, linhaOrigem, colunaOrigem,
                linhaDestino, colunaDestino)) {
            return "I0";
        }

        return destino;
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

    public void aplicarEstrategia(){

    }

    @Override
    public ArrayList<Jogador> iniciarJogo() {
        return null;
    }

    @Override
    public void jogarTurno(Jogador jogador) {

    }

    @Override
    public boolean jogoAcabou() {
        return false;
    }
}
