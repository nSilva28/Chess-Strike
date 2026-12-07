public class Partida {
    private final Modo modo;
    private Peao portadorObjetivo;
    private int rodadasRestantes;
    private char vencedor = '\0';

    public Partida(Modo modo) {
        this.modo = modo;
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

    public char getVencedor() {
        return vencedor;
    }

    public int getRodadasRestantes() {
        return rodadasRestantes;
    }
}