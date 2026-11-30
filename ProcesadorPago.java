public final class ProcesadorPago {
    private final ServicioDePago pasarela;
    public ProcesadorPago(ServicioDePago pasarela) { this.pasarela = pasarela; }
    public boolean procesar(String pedido, double importe) { return pasarela.cobrar(pedido, importe); }
}
