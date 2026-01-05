package herenciapersona;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MainPersona {

    public static void main(String[] args) {

        List<String> personas = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            menu();
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1 -> {
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Cédula: ");
                    String cedula = sc.nextLine();
                    System.out.print("Universidad: ");
                    String universidad = sc.nextLine();
                    System.out.print("Carrera: ");
                    String carrera = sc.nextLine();

                    String alumnoPre = "PREGRADO | Nombre: " + nombre +
                            ", Cedula: " + cedula +
                            ", Universidad: " + universidad +
                            ", Carrera: " + carrera;

                    personas.add(alumnoPre);
                }

                case 2 -> {
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Cédula: ");
                    String cedula = sc.nextLine();
                    System.out.print("Universidad: ");
                    String universidad = sc.nextLine();
                    System.out.print("Tesis: ");
                    String tesis = sc.nextLine();

                    String alumnoMag = "MAESTRIA | Nombre: " + nombre +
                            ", Cedula: " + cedula +
                            ", Universidad: " + universidad +
                            ", Tesis: " + tesis;

                    personas.add(alumnoMag);
                }

                case 3 -> {
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Cédula: ");
                    String cedula = sc.nextLine();
                    System.out.print("Especialidad: ");
                    String especialidad = sc.nextLine();
                    System.out.print("Horas trabajadas: ");
                    int horas = sc.nextInt();
                    sc.nextLine();

                    double sueldo = horas * 35;

                    String profesorHora = "PROFESOR | Nombre: " + nombre +
                            ", Cedula: " + cedula +
                            ", Especialidad: " + especialidad +
                            ", Horas: " + horas +
                            ", Sueldo: $" + sueldo;

                    personas.add(profesorHora);
                }

                case 4 -> {
                    System.out.println("\nListado de personas:");
                    for (String p : personas) {
                        System.out.println(p);
                    }
                }

                case 5 -> {
                    System.out.println("\nListado de Alumnos Pregrado:");
                    for (String p : personas) {
                        if (p.startsWith("PREGRADO")) {
                            System.out.println(p);
                        }
                    }
                }

                case 6 -> {
                    System.out.println("\nListado de Alumnos Maestría:");
                    for (String p : personas) {
                        if (p.startsWith("MAESTRIA")) {
                            System.out.println(p);
                        }
                    }
                }

                case 7 -> {
                    System.out.println("\nDatos de Profesores (Cedula, Horas, Sueldo):");
                    for (String p : personas) {
                        if (p.startsWith("PROFESOR")) {
                            System.out.println(p);
                        }
                    }
                }

                case 8 -> System.out.println("Saliendo");

                default -> System.out.println("Opción inválida.");
            }

        } while (opcion != 8);

        sc.close();
    }

    public static void menu() {
        System.out.println("Seleccione la opción:");
        System.out.println("1. Alumno Pregrado");
        System.out.println("2. Alumno Magster");
        System.out.println("3. Profesor Hora");
        System.out.println("4. Mostrar listado");
        System.out.println("5. Listar alumnos pregrado");
        System.out.println("6. Listar alumnos maestria");
        System.out.println("7. Datos Profesores (Cedula, Horas, Sueldo)");
        System.out.println("8. Salir");
        System.out.print("Opción: ");
    }
}
