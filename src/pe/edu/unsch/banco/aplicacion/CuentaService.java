package pe.edu.unsch.banco.aplicacion;

import pe.edu.unsch.banco.dominio.CuentaBancaria;
import java.math.BigDecimal;

public class CuentaService {
    private CuentaBancaria cuenta;
    private final MovimientoRepository repository;

    public CuentaService(MovimientoRepository repository) {
        this.repository = repository;
    }

    public void registrarCuenta(String titular, BigDecimal saldoInicial) {
        if (this.cuenta != null) {
            throw new IllegalStateException("Ya existe una cuenta activa. No se puede reemplazar.");
        }
        this.cuenta = new CuentaBancaria(titular, saldoInicial);
        repository.guardar(
                "Cuenta creada | Titular: " + titular +
                        " | Saldo inicial: S/ " + saldoInicial
        );
    }

    public void depositar(BigDecimal monto) {
        validarCuentaActiva();
        cuenta.depositar(monto);
        repository.guardar(
                "Titular: " + cuenta.getTitular() +
                        " | Deposito: S/ " + monto +
                        " | Saldo actual: S/ " + cuenta.getSaldo()
        );
    }

    public void retirar(BigDecimal monto) {
        validarCuentaActiva();
        cuenta.retirar(monto);
        repository.guardar(
                "Titular: " + cuenta.getTitular() +
                        " | Retiro: S/ " + monto +
                        " | Saldo actual: S/ " + cuenta.getSaldo()
        );
    }

    public String consultarSaldo() {
        validarCuentaActiva();
        return "Titular: " + cuenta.getTitular() + "\nSaldo: S/ " + cuenta.getSaldo();
    }

    private void validarCuentaActiva() {
        if (this.cuenta == null) {
            throw new IllegalStateException("No hay ninguna cuenta registrada.");
        }
    }
}