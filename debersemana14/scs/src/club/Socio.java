package club;
import java.util.ArrayList;

public abstract class Socio {
    protected String cedula, nombre;
    protected double fondos;
    protected ArrayList<Factura> facturas;
    protected ArrayList<String> autorizados;

    public Socio(String pCedula, String pNombre, double pFondos) {
        this.cedula = pCedula;
        this.nombre = pNombre;
        this.fondos = pFondos;
        this.facturas = new ArrayList<>();
        this.autorizados = new ArrayList<>();
    }

    public abstract void aumentarFondos(double pMonto) throws Exception;

    public void registrarConsumo(String pNombre, String pConcepto, double pValor) throws Exception {
        if (pValor > fondos) throw new Exception("Fondos insuficientes (Saldo actual: $" + fondos + ")");
        facturas.add(new Factura(pNombre, pConcepto, pValor));
    }

    public String darCedula() { return cedula; }
    public String darNombre() { return nombre; }
    public double darFondos() { return fondos; }
    public ArrayList<Factura> darFacturas() { return facturas; }
    public ArrayList<String> darAutorizados() { return autorizados; }
}

class SocioRegular extends Socio {
    public SocioRegular(String c, String n) { super(c, n, 50.0); }
    @Override
    public void aumentarFondos(double m) throws Exception {
        if (fondos + m > 1000.0) throw new Exception("El tope máximo Regular es $1000.");
        fondos += m;
    }
}

class SocioVIP extends Socio {
    public SocioVIP(String c, String n) { super(c, n, 100.0); }
    @Override
    public void aumentarFondos(double m) throws Exception {
        if (fondos + m > 5000.0) throw new Exception("El tope máximo VIP es $5000.");
        fondos += m;
    }
}










