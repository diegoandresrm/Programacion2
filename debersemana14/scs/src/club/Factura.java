package club;

public class Factura {
    private String concepto;
    private double valor;
    private String nombre;

    public Factura(String pNombre, String pConcepto, double pValor) {
        this.nombre = pNombre;
        this.concepto = pConcepto;
        this.valor = pValor;
    }

    public double darValor() { return valor; }
    public String darNombre() { return nombre; }
}


