# Sistema Bancario – Clean Architecture (Lab 07-A)

## Requisitos e instrucciones de ejecución
1. Tener instalado **JDK 17 o superior** e **IntelliJ IDEA**.
2. Abrir el proyecto y verificar la estructura de paquetes bajo `pe.edu.unsch.banco`.
3. Ejecutar la clase `epis.edu.unsch.banco.infraestructura.entrada.Main`.
4. Utilizar las 5 opciones del menú: registrar, depositar, retirar, consultar saldo y salir.

## Estructura del proyecto
* `dominio/CuentaBancaria.java`: Entidad con las reglas de negocio bancarias.
* `aplicacion/CuentaService.java`: Casos de uso y coordinación de operaciones.
* `aplicacion/MovimientoRepository.java`: Interfaz (contrato) de persistencia.
* `infraestructura/ArchivoMovimientoRepository.java`: Adaptador que escribe en `movimientos.txt`.
* `Main.java`: Interfaz de consola e inyección de dependencias.

## Regla de dependencias y decisión técnica
* **Regla de dependencias:** `dominio` no importa clases de `aplicacion` ni de `infraestructura`. `aplicacion` no importa clases de `infraestructura`. `ArchivoMovimientoRepository` depende de la interfaz `MovimientoRepository` (inversión de dependencias).
* **Uso de `BigDecimal`:** Se reemplazó `double` por `BigDecimal` para evitar errores de redondeo propios de la aritmética de punto flotante en operaciones financieras.