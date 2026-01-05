package club;
import java.util.ArrayList;

public class Club {
    private ArrayList<Socio> socios;
    public final static int MAX_VIP = 3;

    public Club() { this.socios = new ArrayList<>(); }

    public void afiliarSocio(String c, String n, int tipo) throws Exception {
        if (buscarSocio(c) != null) throw new Exception("La cedula ya existe");

        if (tipo == 1) {
            if (contarVIPs() >= MAX_VIP) throw new Exception("Limite de socios VIP alcanzado");
            socios.add(new SocioVIP(c, n));
        } else if (tipo == 2) {
            socios.add(new SocioRegular(c, n));
        } else {
            throw new Exception("Tipo de suscripcion no valido (Solo 1 o 2)");
        }
    }

    public Socio buscarSocio(String c) {
        for (Socio s : socios) if (s.darCedula().equals(c)) return s;
        return null;
    }

    private int contarVIPs() {
        int vips = 0;
        for (Socio s : socios) if (s instanceof SocioVIP) vips++;
        return vips;
    }

    public double darTotalConsumos(String cedula) throws Exception {
        Socio s = buscarSocio(cedula);
        if (s == null) throw new Exception("Socio no encontrado");
        double total = 0;
        for (Factura f : s.darFacturas()) total += f.darValor();
        return total;
    }

    public boolean sePuedeEliminarSocio(String cedula) throws Exception {
        Socio s = buscarSocio(cedula);
        if (s == null) throw new Exception("No existe el socio");
        if (s instanceof SocioVIP) throw new Exception("No se pueden eliminar socios VIP");
        if (!s.darFacturas().isEmpty()) throw new Exception("El socio tiene facturas pendientes");
        if (s.darAutorizados().size() > 1) throw new Exception("Tiene mas de un autorizado");
        return true;
    }
}