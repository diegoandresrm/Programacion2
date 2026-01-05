package abstractas.negocio;

import java.util.ArrayList;
import java.util.List;

public class Empleado {

    private String cedula;
    private String nombre;
    private List<MetodoAutenticacion> autenticaciones;

    public Empleado(String cedula, String nombre) {
        this.cedula = cedula;
        this.nombre = nombre;
        autenticaciones = new ArrayList<>();
    }

    public String getCedula() {
        return cedula;
    }

    public String getNombre() {
        return nombre;
    }

    public List<MetodoAutenticacion> getAutenticaciones() {
        return autenticaciones;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void agregarAutenticacion(MetodoAutenticacion me) {
        autenticaciones.add(me);
    }

    public int cantidadMetodoHuella(){
        int cont = 0;
        for(MetodoAutenticacion me: autenticaciones){
            if(me instanceof HuellaDigital){
                cont++;
            }
        }
        return cont;
    }

    public int cantidadMetodoToken(){
        int cont = 0;
        for(MetodoAutenticacion me: autenticaciones){
            if(me instanceof TokenSeguridad){
                cont++;
            }
        }
        return cont;
    }

    public int cantidadMetodoFacial(){
        int cont = 0;
        for(MetodoAutenticacion me: autenticaciones){
            if(me instanceof ReconocimientoFacial){
                cont++;
            }
        }
        return cont;
    }

    public String umbralSeguridadSuperior(int umbral){
        String metodos = "";
        for(MetodoAutenticacion me: autenticaciones){
            if(me.getNivelSeguridad()> umbral){
                if(me instanceof HuellaDigital){
                    metodos += "Huella Digital";
                } else if(me instanceof ReconocimientoFacial){
                    metodos += "Reconocimiento Facial";
                } else {
                    metodos += "Token Seguridad";
                }
            }
        }
        return metodos;
    }

    public boolean autenticar(String metodo, String dato){
        boolean entro=false;
        for(MetodoAutenticacion me: autenticaciones){
            if(me instanceof HuellaDigital)
                entro=me.autenticar((dato));
            else if (me instanceof ReconocimientoFacial)
                entro=me.autenticar(dato);
            else
                entro=me.autenticar(dato);
            if(entro)
                return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return "Empleado{" +
                "cedula='" + cedula + '\'' +
                ", nombre='" + nombre + '\'' +
                ", autenticaciones=" + autenticaciones +
                '}';
    }

}

