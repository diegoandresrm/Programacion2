package herenciapersona;

public class Profesor extends Persona {
    private String especialidad;

    public Profesor(String cedula, String nombre, String especialidad) {
        super(cedula, nombre);
        especialidad = especialidad;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        especialidad = especialidad;
    }

    @Override
    public String toString() {
        return super.toString() +
                "Especialidad='" + especialidad + '\'' +
                '}';
    }
}
