package epis.edu.unsch.banco.aplicacion;

import epis.edu.unsch.banco.aplicacion.puertos.CuentaUseCase;
import epis.edu.unsch.banco.aplicacion.puertos.MovimientoRepository;
import epis.edu.unsch.banco.dominio.CuentaBancaria;

import java.math.BigDecimal;

public class CuentaService implements CuentaUseCase {
    private CuentaBancaria cuenta;
    private final MovimientoRepository repository;

    public CuentaService(MovimientoRepository repository) {
        this.repository = repository;
    }

    @Override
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

    @Override
    public void depositar(BigDecimal monto) {
        validarCuentaActiva();
        cuenta.depositar(monto);
        repository.guardar(
                "Titular: " + cuenta.getTitular() +
                        " | Deposito: S/ " + monto +
                        " | Saldo actual: S/ " + cuenta.getSaldo()
        );
    }

    @Override
    public void retirar(BigDecimal monto) {
        validarCuentaActiva();
        cuenta.retirar(monto);
        repository.guardar(
                "Titular: " + cuenta.getTitular() +
                        " | Retiro: S/ " + monto +
                        " | Saldo actual: S/ " + cuenta.getSaldo()
        );
    }

    @Override
    public BigDecimal consultarSaldo() {
        validarCuentaActiva();
        return cuenta.getSaldo();
    }

    @Override
    public String consultarTitular() {
        validarCuentaActiva();
        return cuenta.getTitular();
    }

    private void validarCuentaActiva() {
        if (this.cuenta == null) {
            throw new IllegalStateException("No hay ninguna cuenta registrada.");
        }
    }
}