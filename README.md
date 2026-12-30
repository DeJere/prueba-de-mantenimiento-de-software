# Sistema de Gestión Contable — Evaluación Parcial

Proyecto reconstruido y corregido mediante ingeniería inversa y reingeniería a partir de `SistemaGestionContable.jar`.

## Contenido del repositorio

- `evalucac/`: Proyecto Java Maven completo (paquete `contable`), listo para abrir, compilar y ejecutar en Apache NetBeans o IntelliJ IDEA.
- `SistemaGestionContable_Corregido.jar`: Archivo ejecutable corregido (`Main-Class: contable.Main`).
- `capturas/`: Evidencias de la aplicación original, estructura del JAR, cambios de código de los cinco errores, comparaciones antes/después y validación de pruebas.

## Cinco errores corregidos

| # | Clase | Método | Antes (error) | Después (corregido) |
|---|---|---|---|---|
| 1 | `contable.Facturacion` | `calcular(subtotal, descuento)` | `return subtotal - descuento + subtotal * 0.15;` | `double baseImponible = subtotal - descuento; return baseImponible + baseImponible * 0.15;` |
| 2 | `contable.Descuentos` | `calcular(precio, descuento)` | `return precio + precio * descuento / 100.0;` | `return precio - precio * descuento / 100.0;` |
| 3 | `contable.Nomina` | `calcular(sueldo, aporte)` | `return sueldo + aporte;` | `return sueldo - aporte;` |
| 4 | `contable.Inventario` | `calcular(stock, vendidas)` | `return stock + vendidas;` | `return stock - vendidas;` |
| 5 | `contable.Utilidades` | `calcular(ingresos, gastos)` | `return ingresos + gastos;` | `return ingresos - gastos;` |

## Compilación y ejecución

Desde la carpeta `evalucac` (o abriendo `evalucac` en Apache NetBeans / IntelliJ IDEA):

```bash
mvn clean package
java -jar target/SistemaGestionContable.jar
```

Ejecución directa del JAR corregido:

```bash
java -jar SistemaGestionContable_Corregido.jar
```