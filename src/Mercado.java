import java.util.Locale;
import java.util.Scanner;

public class Mercado {
    private static final int PRECO_KIT = 175;

    public int getPrecoKit() {
        return PRECO_KIT;
    }

    public Peca escolherPromocao(Peao peao, int linha, int coluna, Scanner input) {
        while (true) {
            System.out.print("Promover para Dama (D), Torre (T), Bispo (B) ou Cavalo (C): ");
            if (!input.hasNextLine()) return null;

            String escolha = input.nextLine().trim().toUpperCase(Locale.ROOT);
            char lado = peao.getLado();

            switch (escolha) {
                case "D":
                    return new Dama(linha, coluna, lado);
                case "T":
                    Torre torre = new Torre(linha, coluna, lado);
                    torre.registrarMovimento();
                    return torre;
                case "B":
                    return new Bispo(linha, coluna, lado);
                case "C":
                    return new Cavalo(linha, coluna, lado);
                default:
                    System.out.println("Escolha inválida.");
            }
        }
    }
    public boolean comprarKit(Jogador jogador, Peca peca, TipoKit kit, Modo modo) {
        if (jogador == null || peca == null || kit == null || modo == null) {
            return false;
        }

        if (peca.getLado() != jogador.getLado() || peca.getKit() != TipoKit.NENHUM) {
            return false;
        }

        if (jogador.getLado() == 'T') {
            if (!(peca instanceof Peao))
                return false;

            if (modo == Modo.BOMBA && kit != TipoKit.BOMBA)
                return false;
            if (modo == Modo.REFEM && kit != TipoKit.CAPTURA)
                return false;
        }
        else if (jogador.getLado() == 'C') {
            if (kit != TipoKit.DESARME)
                return false;
        } else {
            return false;
        }

        if (jogador.getLado() == 'C' && !jogador.pagar(PRECO_KIT))
            return false;

        peca.setKit(kit);
        return true;
    }
}