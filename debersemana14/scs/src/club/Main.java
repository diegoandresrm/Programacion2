package club;
import java.util.Scanner;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in).useLocale(Locale.US);
        Club club = new Club();
        int op = 0;

        do {
            try {
                System.out.println("\n--- GESTION DE SOCIOS ---");
                System.out.println("1. Afiliar socio");
                System.out.println("2. Aumentar fondos");
                System.out.println("3. Registrar consumo");
                System.out.println("4. Ver total consumos");
                System.out.println("5. Validar eliminacion");
                System.out.println("6. Salir");
                System.out.print("Elige una opcion: ");

                op = sc.nextInt();

                switch (op) {
                    case 1:
                        System.out.print("Cedula: "); String c = sc.next();
                        System.out.print("Nombre: "); String n = sc.next();
                        System.out.print("Tipo (1.VIP / 2.Regular): ");
                        int tipo = sc.nextInt();
                        club.afiliarSocio(c, n, tipo);
                        System.out.println("Socio afiliado con exito");
                        break;

                    case 2:
                        System.out.print("Cedula: "); String ce = sc.next();
                        Socio s = club.buscarSocio(ce);
                        if (s == null) throw new Exception("Socio no encontrado");
                        System.out.print("Monto a depositar: ");
                        s.aumentarFondos(sc.nextDouble());
                        System.out.println("Saldo actualizado: $" + s.darFondos());
                        break;
                    case 3:
                        System.out.print("Cedula: "); String cs = sc.next();
                        Socio soc = club.buscarSocio(cs);
                        if (soc == null) throw new Exception("Socio no existe");
                        System.out.print("Monto: ");
                        soc.registrarConsumo(soc.darNombre(), "Consumo", sc.nextDouble());
                        System.out.println("Consumo registrado");
                        break;
                    case 4:
                        System.out.print("Cedula: ");
                        System.out.println("Total: $" + club.darTotalConsumos(sc.next()));
                        break;
                    case 5:
                        System.out.print("Cedula: ");
                        if (club.sePuedeEliminarSocio(sc.next())) {
                            System.out.println("El socio se puede eliminar");
                        }
                        break;
                }
            } catch (java.util.InputMismatchException e) {
                System.out.println("Error: Ingresa solo numeros");
                sc.nextLine();
            } catch (Exception e) {
                System.out.println("Aviso: " + e.getMessage());
            }
        } while (op != 6);
    }
}