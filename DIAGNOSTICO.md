# Diagnóstico de Arquitectura – SistemaBancario

## 1. Tabla de responsabilidades y problemas de mantenimiento
| Responsabilidad | Ubicación en `SistemaBancario` | ¿Por qué dificulta el mantenimiento? | Cambio de requisito que obligaría a modificar la clase |
| :--- | :--- | :--- | :--- |
| Capturar entrada | `Scanner scanner` y `Scanner entrada` | Ata el programa a la consola y duplica lectores sobre `System.in`. | Migrar a una interfaz gráfica (JavaFX), web o API REST. |
| Validar operaciones | `depositar()` y `retirar()` | Mezcla reglas de negocio con lectura de datos e impresiones. | Cambiar políticas bancarias (ej. montos mínimos o comisiones). |
| Actualizar saldos | `registrarCuenta()`, `depositar()`, `retirar()` | Muta el estado directamente desde métodos de consola usando `double`. | Soportar múltiples cuentas o cambiar a `BigDecimal`. |
| Escribir archivos | `guardarMovimiento()` | Acopla el sistema directamente a `FileWriter` y a `movimientos.txt`. | Cambiar el almacenamiento a una base de datos (JDBC/H2 o MySQL). |
| Imprimir resultados | `System.out.println` en todos los métodos | Impide reutilizar la lógica sin imprimir en consola. | Devolver respuestas en JSON o mostrar alertas en pantalla. |
| Coordinar el flujo | `main()` y menú `switch` | Concentra la orquestación y el control en una sola clase. | Separar el menú en un controlador independiente. |

## 2. Defectos específicos identificados en el código inicial
* **Sobrescritura de cuenta activa:** `registrarCuenta()` reemplaza `titular` y `saldo` sin verificar si ya existe una cuenta activa.
* **Operaciones sin cuenta registrada:** `depositar()`, `retirar()` y `consultarSaldo()` se ejecutan aunque no exista una cuenta creada.
* **Saldo inicial sin validar:** Permite registrar cuentas con saldo inicial negativo.
* **Uso de `double`:** Puede generar errores de precisión decimal en cálculos monetarios.
* **Doble `Scanner`:** Instancia un `Scanner` como atributo de clase y otro dentro de `main()`.

## 3. Respuestas a preguntas orientadoras
* **¿Qué sucede si cambiamos el archivo por una base de datos?** En el diseño original habría que modificar la misma clase que contiene las reglas del banco y el menú. Con Clean Architecture solo se agrega una nueva clase en infraestructura que implemente `MovimientoRepository`.
* **¿Por qué la entidad bancaria no debería utilizar `Scanner` o `FileWriter`?** Porque el dominio solo debe contener reglas de negocio puras; depender de entrada por consola o archivos acopla el negocio a detalles técnicos externos.
* **¿Qué pasaría al registrar una cuenta distinta?** En el código inicial se reemplaza silenciosamente la cuenta anterior y se pierde su estado. En la refactorización se bloquea la operación informando que ya existe una cuenta activa.