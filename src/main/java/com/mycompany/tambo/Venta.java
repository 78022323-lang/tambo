package com.mycompany.tambo;

public class Venta {

    private final Producto producto;
    private final int cantidad;

    private static final double IGV = 0.18;

    public Venta(Producto producto, int cantidad) {

        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que cero");
        }

        if (cantidad > producto.getStock()) {
            throw new IllegalArgumentException("Stock insuficiente para la venta");
        }

        this.producto = producto;
        this.cantidad = cantidad;
    }

    public double calcularSubtotal() {
        return producto.getPrecio() * cantidad;
    }

    public double calcularIGV() {
        return calcularSubtotal() * IGV;
    }

    public double calcularTotal() {
        return calcularSubtotal() + calcularIGV();
    }

    public String obtenerDetalleVenta() {

        StringBuilder detalle = new StringBuilder();

        detalle.append("Producto: ").append(producto.getNombre())
               .append("\nCategoría: ").append(producto.getCategoria())
               .append("\nPrecio unitario: S/. ").append(producto.getPrecio())
               .append("\nCantidad: ").append(cantidad)
               .append("\n\nDetalle de Pago:")
               .append("\nSubtotal: S/. ").append(calcularSubtotal())
               .append("\nIGV (18%): S/. ").append(calcularIGV())
               .append("\nTOTAL A PAGAR: S/. ").append(calcularTotal());

        return detalle.toString();
    }
}
