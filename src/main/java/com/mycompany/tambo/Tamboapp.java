package com.mycompany.tambo;

import java.util.Scanner;

public class Tamboapp {

    public static void main(String[] args) {

        try (Scanner scanner = new Scanner(System.in)) {

            System.out.println("=== BIENVENIDO A TAMBO ===");

            System.out.print("Ingrese nombre del producto: ");
            String nombre = scanner.nextLine();

            System.out.print("Ingrese categoría del producto: ");
            String categoria = scanner.nextLine();

            System.out.print("Ingrese precio del producto: ");
            double precio = scanner.nextDouble();
            scanner.nextLine(); // 🔹 LIMPIA BUFFER

            System.out.print("Ingrese stock disponible: ");
            int stock = scanner.nextInt();
            scanner.nextLine(); // 🔹 LIMPIA BUFFER

            Producto producto = new Producto(nombre, categoria, precio, stock);

            System.out.print("Ingrese cantidad a comprar: ");
            int cantidad = scanner.nextInt();

            Venta venta = new Venta(producto, cantidad);

            System.out.println("\n=== BOLETA DE VENTA ===");
            System.out.println(venta.obtenerDetalleVenta());

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
