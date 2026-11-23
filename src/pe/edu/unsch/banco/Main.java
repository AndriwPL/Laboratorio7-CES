package pe.edu.unsch.banco;

import pe.edu.unsch.banco.aplicacion.CuentaService;
import pe.edu.unsch.banco.aplicacion.MovimientoRepository;
import pe.edu.unsch.banco.infraestructura.ArchivoMovimientoRepository;

import java.math.BigDecimal;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        MovimientoRepository repository = new ArchivoMovimientoRepository();
        CuentaService service = new CuentaService(repository);

        System.out.println("AVISO: La cuenta activa no se restaura automáticamente al reiniciar.");
        System.out.println("El archivo movimientos.txt solo guarda un historial de operaciones.");

        int opcion = 0;
        do {
            System.out.println("\n=== SISTEMA BANCARIO ===");
            System.out.println("1. Registrar cuenta");
            System.out.println("2. Depositar dinero");
            System.out.println("3. Retirar dinero");
            System.out.println("4. Consultar saldo");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opcion: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine());

                switch (opcion) {
                    case 1:
                        System.out.print("Ingrese titular: ");
                        String titular = scanner.nextLine();
                        System.out.print("Ingrese saldo inicial: ");
                        BigDecimal saldoInicial = new BigDecimal(scanner.nextLine());
                        service.registrarCuenta(titular, saldoInicial);
                        System.out.println("Cuenta registrada.");
                        break;
                    case 2:
                        System.out.print("Monto a depositar: ");
                        BigDecimal deposito = new BigDecimal(scanner.nextLine());
                        service.depositar(deposito);
                        System.out.println("Deposito exitoso.");
                        break;
                    case 3:
                        System.out.print("Monto a retirar: ");
                        BigDecimal retiro = new BigDecimal(scanner.nextLine());
                        service.retirar(retiro);
                        System.out.println("Retiro exitoso.");
                        break;
                    case 4:
                        System.out.println(service.consultarSaldo());
                        break;
                    case 5:
                        System.out.println("Saliendo del sistema...");
                        break;
                    default:
                        System.out.println("Opcion invalida.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Ingrese un valor numérico válido.");
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Operación rechazada: " + e.getMessage());
            }
        } while (opcion != 5);

        scanner.close();
    }
}