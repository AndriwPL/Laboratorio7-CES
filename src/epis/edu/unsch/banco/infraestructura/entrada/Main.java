package epis.edu.unsch.banco.infraestructura.entrada;

import epis.edu.unsch.banco.aplicacion.CuentaService;
import epis.edu.unsch.banco.aplicacion.puertos.CuentaUseCase;
import epis.edu.unsch.banco.aplicacion.puertos.MovimientoRepository;
import epis.edu.unsch.banco.infraestructura.salida.ArchivoMovimientoRepository;
import epis.edu.unsch.banco.infraestructura.salida.MemoriaMovimientoRepository;

import java.math.BigDecimal;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // ============================================================
        // PUNTO DE COMPOSICIÓN: Comentar una línea y descomentar la otra
        // ============================================================
        // Prueba A: Adaptador de archivo TXT
        // MovimientoRepository repository = new ArchivoMovimientoRepository();

        // Prueba B: Adaptador en memoria (sustituye la línea anterior)
        MovimientoRepository repository = new MemoriaMovimientoRepository();

        CuentaUseCase servicio = new CuentaService(repository);

        System.out.println("AVISO: El historial (TXT o Memoria) no restaura la cuenta al reiniciar.");

        int opcion = 0;
        do {
            System.out.println("\n=== SISTEMA BANCARIO (HEXAGONAL) ===");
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
                        servicio.registrarCuenta(titular, saldoInicial);
                        System.out.println("Cuenta registrada.");
                        break;
                    case 2:
                        System.out.print("Monto a depositar: ");
                        BigDecimal deposito = new BigDecimal(scanner.nextLine());
                        servicio.depositar(deposito);
                        System.out.println("Deposito exitoso.");
                        break;
                    case 3:
                        System.out.print("Monto a retirar: ");
                        BigDecimal retiro = new BigDecimal(scanner.nextLine());
                        servicio.retirar(retiro);
                        System.out.println("Retiro exitoso.");
                        break;
                    case 4:
                        System.out.println("Titular: " + servicio.consultarTitular());
                        System.out.println("Saldo: S/ " + servicio.consultarSaldo());
                        break;
                    case 5:
                        System.out.println("Saliendo del sistema...");
                        if (repository instanceof MemoriaMovimientoRepository memRepo) {
                            System.out.println("\n--- Historial registrado en Memoria (ArrayList) ---");
                            memRepo.listarMovimientos().forEach(System.out::println);
                        }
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