package negocio;

import util.Utilitaria;
import negocio.Propietario;
import negocio.Vehiculo;

import java.util.List;
import java.util.Scanner;

public class MainVehiculo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Utilitaria util = new Utilitaria();

        int op;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Agregar propietario");
            System.out.println("2. Agregar automovil");
            System.out.println("3. Agregar motocicleta");
            System.out.println("4. Mostrar propietarios");
            System.out.println("5. Mostrar vehiculos");
            System.out.println("6. Buscar vehiculo por marca");
            System.out.println("7. Listar motocicletas");
            System.out.println("8. Listar traccion de automoviles por marca");
            System.out.println("9. Matricular vehiculo");
            System.out.println("10. Salir");
            System.out.print("Opcion: ");

            op = sc.nextInt();
            sc.nextLine();

            switch (op) {

                case 1: {
                    String nombre, cedula, telefono;
                    System.out.print("Nombre: ");
                    nombre = sc.nextLine();
                    System.out.print("Cedula: ");
                    cedula = sc.nextLine();
                    System.out.print("Telefono: ");
                    telefono = sc.nextLine();

                    util.agregarPropietario(nombre, cedula, telefono);
                    System.out.println("Propietario agregado");
                    break;
                }

                case 2: {
                    String marca, modelo, tipo, traccion, cedula;
                    int anio;

                    System.out.print("Cedula propietario: ");
                    cedula = sc.nextLine();
                    Propietario p = util.buscarPropietario(cedula);

                    if (p != null) {
                        System.out.print("Marca: ");
                        marca = sc.nextLine();
                        System.out.print("Modelo: ");
                        modelo = sc.nextLine();
                        System.out.print("Año: ");
                        anio = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Tipo: ");
                        tipo = sc.nextLine();
                        System.out.print("Traccion: ");
                        traccion = sc.nextLine();

                        util.agregarAutomovil(marca, modelo, anio, p, tipo, traccion);
                        System.out.println("Automovil agregado");
                    } else {
                        System.out.println("Propietario no encontrado");
                    }
                    break;
                }

                case 3: {
                    String marca, modelo, altura, arranque, cedula;
                    int anio;

                    System.out.print("Cedula propietario: ");
                    cedula = sc.nextLine();
                    Propietario p = util.buscarPropietario(cedula);

                    if (p != null) {
                        System.out.print("Marca: ");
                        marca = sc.nextLine();
                        System.out.print("Modelo: ");
                        modelo = sc.nextLine();
                        System.out.print("Año: ");
                        anio = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Altura: ");
                        altura = sc.nextLine();
                        System.out.print("Arranque: ");
                        arranque = sc.nextLine();

                        util.agregarMotocicleta(marca, modelo, anio, p, altura, arranque);
                        System.out.println("Motocicleta agregada");
                    } else {
                        System.out.println("Propietario no encontrado");
                    }
                    break;
                }

                case 4:
                    System.out.println("\n--- PROPIETARIOS ---");
                    System.out.println(util.obtenerListaPropietario());
                    break;

                case 5:
                    System.out.println("\n--- VEHICULOS ---");
                    System.out.println(util.obtenerListaSVehiculo());
                    break;

                case 6: {
                    String marca;
                    System.out.print("Marca a buscar: ");
                    marca = sc.nextLine();

                    List<Vehiculo> lista = util.buscarVehiculo(marca);
                    if (lista.isEmpty()) {
                        System.out.println("No hay vehiculos de esa marca");
                    } else {
                        for (Vehiculo v : lista) {
                            System.out.println(v);
                        }
                    }
                    break;
                }

                case 7:
                    System.out.println("\n--- MOTOCICLETAS ---");
                    System.out.println(util.listarMotocicletas());
                    break;

                case 8: {
                    String marca;
                    System.out.print("Marca: ");
                    marca = sc.nextLine();
                    System.out.println(util.listarTraccionAutomovilMarca(marca));
                    break;
                }

                case 9: {
                    String cedula, marca;
                    int anio;

                    System.out.print("Cedula propietario: ");
                    cedula = sc.nextLine();
                    System.out.print("Marca: ");
                    marca = sc.nextLine();
                    System.out.print("Año: ");
                    anio = sc.nextInt();
                    sc.nextLine();

                    int valor = util.matricular(cedula, anio, marca);
                    if (valor > 0)
                        System.out.println("Vehiculo matriculado. Valor: $" + valor);
                    else
                        System.out.println("No se pudo matricular");
                    break;
                }

                case 10:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opcion incorrecta");
            }

        } while (op != 10);

        sc.close();
    }
}
