# Modelo del sistema · Donny

El paquete `modelo` contiene las clases que representan productos, clientes y ventas.

## Relaciones

```text
Registro (abstracta)
  ├── Producto
  └── Cliente

Venta ── 1 Cliente
Venta ── 1..* DetalleVenta
DetalleVenta ── 1 Producto
```

`Producto` y `Cliente` heredan el identificador y el nombre de `Registro` e implementan `mostrarResumen()`.

Cada `DetalleVenta` conserva el precio unitario y la cantidad del producto. `Venta` agrupa los detalles y calcula el total redondeado a dos decimales.

## Evidencias

- [Compilación y clase Venta](../../capturas/donny/Evidencia_Venta_Compilacion.png)
- [Prueba de venta](../../capturas/donny/Evidencia_Prueba_Venta.png)
