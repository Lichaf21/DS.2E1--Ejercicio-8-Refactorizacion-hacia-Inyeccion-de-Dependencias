public class Main {
    public static void main(String[] args) {
        PasarelaPago unicaPasarela = PasarelaPago.getInstancia();
        ProcesadorPago pagoWeb = new ProcesadorPago(unicaPasarela);
        ProcesadorPago pagoMovil = new ProcesadorPago(PasarelaPago.getInstancia());
        System.out.println("Pago web aceptado: " + pagoWeb.procesar("PED-501", 2499.50));
        System.out.println("Pago móvil aceptado: " + pagoMovil.procesar("PED-502", 875.00));
        System.out.println("Un mismo servicio inyectado; operaciones: " + unicaPasarela.operaciones());
    }
}
