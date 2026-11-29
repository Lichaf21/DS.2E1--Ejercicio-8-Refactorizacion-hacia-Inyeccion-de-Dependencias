import java.util.ArrayList;
import java.util.List;

public final class PasarelaPago implements ServicioDePago {
    private static final PasarelaPago INSTANCIA = new PasarelaPago();
    private final List<String> operaciones = new ArrayList<>();
    private PasarelaPago() { }
    public static PasarelaPago getInstancia() { return INSTANCIA; }

    @Override public synchronized boolean cobrar(String referencia, double importe) {
        if (referencia == null || referencia.isBlank() || importe <= 0)
            throw new IllegalArgumentException("Referencia e importe positivo requeridos");
        operaciones.add(referencia + ": $" + String.format(java.util.Locale.ROOT, "%.2f", importe));
        return true;
    }
    public synchronized List<String> operaciones() { return List.copyOf(operaciones); }
}
