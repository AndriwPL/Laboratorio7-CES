# Registro de Pruebas – Laboratorio 07-A

| Caso | Acción | Resultado esperado | Resultado obtenido | Estado |
| :--- | :--- | :--- | :--- | :--- |
| P01 | Registrar a Ana con S/ 1000 | Cuenta registrada, saldo 1000 | `Cuenta registrada.` Saldo: S/ 1000 | Aprobado |
| P02 | Depositar S/ 200 | Saldo 1200; movimiento registrado | `Deposito exitoso.` Saldo: S/ 1200 | Aprobado |
| P03 | Retirar S/ 150 | Saldo 1050; movimiento registrado | `Retiro exitoso.` Saldo: S/ 1050 | Aprobado |
| P04 | Retirar S/ 2000 | Operación rechazada; saldo 1050 | `Operación rechazada: Fondos insuficientes para el retiro.` | Aprobado |
| P05 | Depositar S/ -10 | Operación rechazada; saldo intacto | `Operación rechazada: El monto a depositar debe ser mayor a cero.` | Aprobado |
| P06 | Registrar nueva cuenta sin reiniciar | No reemplaza la cuenta activa | `Operación rechazada: Ya existe una cuenta activa. No se puede reemplazar.` | Aprobado |
| P07 | Salir y abrir nuevamente | Advertir que la cuenta no se restaura automáticamente | Muestra aviso inicial y al consultar indica que no hay cuenta registrada. | Aprobado |

## Verificación de `movimientos.txt`
El archivo `movimientos.txt` se generó correctamente con las 3 operaciones exitosas (P01, P02 y P03). Se deja constancia expresa de que este archivo funciona únicamente como un **historial de movimientos (bitácora)** y **no** como un almacenamiento completo para restaurar cuentas al reiniciar el sistema.