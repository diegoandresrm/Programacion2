package abstractas.utilitario;

import abstractas.negocio.Empleado;
import abstractas.negocio.HuellaDigital;
import abstractas.negocio.TokenSeguridad;
import abstractas.negocio.ReconocimientoFacial;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Util {

    private List<Empleado> empleados;

    public Util(){
        empleados = new ArrayList<>();
    }

    public void agregarEmpleado(String cedula, String nombre){
        if (buscarEmpleado(cedula) == -1)
            empleados.add(new Empleado(cedula, nombre));
        else
            System.out.println("Empleado ya existe");
    }

    public int buscarEmpleado(String cedula){
        for (int i = 0; i < empleados.size(); i++){
            if (empleados.get(i).getCedula().equals(cedula))
                return i;
        }
        return -1;
    }

    public void agregarHuellaDigital(String cedula, int nivel, String patron){
        int i = buscarEmpleado(cedula);
        if (i != -1)
            empleados.get(i)
                    .agregarAutenticacion(
                            new HuellaDigital(nivel, patron));
        else
            System.out.println("Empleado no registrado");
    }

    public void agregarToken(String cedula, int nivel, String codigo){
        int i = buscarEmpleado(cedula);
        if (i != -1)
            empleados.get(i)
                    .agregarAutenticacion(
                            new TokenSeguridad(nivel, codigo));
        else
            System.out.println("Empleado no registrado");
    }

    public void agregarReconocimiento(String cedula, int nivel,
                                      String mapa, double precision){
        int i = buscarEmpleado(cedula);
        if (i != -1)
            empleados.get(i)
                    .agregarAutenticacion(
                            new ReconocimientoFacial(nivel, mapa, precision));
        else
            System.out.println("Empleado no registrado");
    }

    public static void main(String[] args) {

        Util util = new Util();
        Scanner sc = new Scanner(System.in);
        int op;

        do {
            System.out.println("MENU");
            System.out.println("1. agregar empleado");
            System.out.println("2. agregar token seguridad");
            System.out.println("3. agregar reconocimiento facial");
            System.out.println("4. agregar huella digital");
            System.out.println("5. mostrar datos de empleados (todos)");
            System.out.println("6. buscar empleado y mostrar datos");
            System.out.println("7. total metodos autenticacion empleado");
            System.out.println("8. total metodos huella empleado");
            System.out.println("9. total metodos token empleado");
            System.out.println("10. total metodos facial empleado");
            System.out.println("11. metodos mayor a umbral de empleado");
            System.out.println("12. autenticar empleado");
            System.out.println("13. mostrar metodos huella empleado");
            System.out.println("14. salir");
            System.out.print("opcion: ");

            op = sc.nextInt();
            sc.nextLine();

            switch (op){

                case 1:
                    System.out.print("cedula: ");
                    String cedula = sc.nextLine();
                    System.out.print("nombre: ");
                    String nombre = sc.nextLine();
                    util.agregarEmpleado(cedula, nombre);
                    break;

                case 2:
                    System.out.print("cedula: ");
                    cedula = sc.nextLine();
                    System.out.print("nivel seguridad: ");
                    int nivel = sc.nextInt();
                    sc.nextLine();
                    System.out.print("codigo token: ");
                    String token = sc.nextLine();
                    util.agregarToken(cedula, nivel, token);
                    break;

                case 3:
                    System.out.print("cedula: ");
                    cedula = sc.nextLine();
                    System.out.print("nivel seguridad: ");
                    nivel = sc.nextInt();
                    sc.nextLine();
                    System.out.print("mapa rostro: ");
                    String mapa = sc.nextLine();
                    System.out.print("precision: ");
                    double precision = sc.nextDouble();
                    sc.nextLine();
                    util.agregarReconocimiento(cedula, nivel, mapa, precision);
                    break;

                case 4:
                    System.out.print("cedula: ");
                    cedula = sc.nextLine();
                    System.out.print("nivel seguridad: ");
                    nivel = sc.nextInt();
                    sc.nextLine();
                    System.out.print("patron huella: ");
                    String patron = sc.nextLine();
                    util.agregarHuellaDigital(cedula, nivel, patron);
                    break;

                case 5:
                    for (Empleado e : util.empleados)
                        System.out.println(e);
                    break;

                case 6:
                    System.out.print("cedula: ");
                    cedula = sc.nextLine();
                    int i = util.buscarEmpleado(cedula);
                    if (i != -1)
                        System.out.println(util.empleados.get(i));
                    else
                        System.out.println("Empleado no encontrado");
                    break;

                case 7:
                    System.out.print("cedula: ");
                    cedula = sc.nextLine();
                    i = util.buscarEmpleado(cedula);
                    if (i != -1)
                        System.out.println("Total: " +
                                util.empleados.get(i)
                                        .getAutenticaciones().size());
                    else
                        System.out.println("Empleado no encontrado");
                    break;

                case 8:
                    System.out.print("cedula: ");
                    cedula = sc.nextLine();
                    i = util.buscarEmpleado(cedula);
                    if (i != -1)
                        System.out.println("Total huellas: " +
                                util.empleados.get(i)
                                        .cantidadMetodoHuella());
                    else
                        System.out.println("Empleado no encontrado");
                    break;

                case 9:
                    System.out.print("cedula: ");
                    cedula = sc.nextLine();
                    i = util.buscarEmpleado(cedula);
                    if (i != -1)
                        System.out.println("Total tokens: " +
                                util.empleados.get(i)
                                        .cantidadMetodoToken());
                    else
                        System.out.println("Empleado no encontrado");
                    break;

                case 10:
                    System.out.print("cedula: ");
                    cedula = sc.nextLine();
                    i = util.buscarEmpleado(cedula);
                    if (i != -1)
                        System.out.println("Total facial: " +
                                util.empleados.get(i)
                                        .cantidadMetodoFacial());
                    else
                        System.out.println("Empleado no encontrado");
                    break;

                case 11:
                    System.out.print("cedula: ");
                    cedula = sc.nextLine();
                    System.out.print("umbral: ");
                    int umbral = sc.nextInt();
                    sc.nextLine();
                    i = util.buscarEmpleado(cedula);
                    if (i != -1)
                        System.out.println(
                                util.empleados.get(i)
                                        .umbralSeguridadSuperior(umbral));
                    else
                        System.out.println("Empleado no encontrado");
                    break;

                case 12:
                    System.out.print("cedula: ");
                    cedula = sc.nextLine();
                    System.out.print("dato autenticacion: ");
                    String dato = sc.nextLine();
                    System.out.println(
                            util.buscarEmpleado(cedula) != -1 &&
                                    util.empleados.get(util.buscarEmpleado(cedula))
                                            .autenticar("", dato)
                                    ? "acceso permitido"
                                    : "acceso denegado");
                    break;
                case 13:
                    System.out.print("cedula: ");
                    cedula = sc.nextLine();
                    i = util.buscarEmpleado(cedula);

                    if (i != -1) {
                        boolean tieneHuella = false;

                        for (var a : util.empleados.get(i).getAutenticaciones()) {
                            if (a instanceof HuellaDigital) {
                                System.out.println(a);
                                tieneHuella = true;
                            }
                        }

                        if (!tieneHuella)
                            System.out.println("El empleado no tiene huellas registradas");
                    } else {
                        System.out.println("Empleado no encontrado");
                    }
                    break;

                case 14:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("opcion invalida");
            }

        } while (op != 14);

        sc.close();
    }
}
