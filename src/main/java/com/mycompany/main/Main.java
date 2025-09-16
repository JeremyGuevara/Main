/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.main;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author PC
 */
public class Main {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            List<Double> carrito = new ArrayList<>();
            
            int opcion;
            do {
                mostrarMenu();
                opcion = leerOpcion(sc);
                
                switch (opcion) {
                    case 1 -> {
                        System.out.print("Ingrese el precio del producto: ");
                        double precio = sc.nextDouble();
                        agregarProducto(carrito, precio);
                    }
                    case 3 -> pagar(carrito, sc);
                    case 4 -> System.out.println("Saliendo del sistema...");
                    default -> System.out.println("⚠️ Opción inválida.");
                }
                
            } while (opcion != 4);
        }
    }

    // --- Métodos sugeridos ---

    static void mostrarMenu() {
        System.out.println("\n=== Tienda Express ===");
        System.out.println("1. Agregar producto");
        System.out.println("3. Pagar");
        System.out.println("4. Salir");
        System.out.print("Seleccione una opción: ");
    }

    static int leerOpcion(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.print("Ingrese un número válido: ");
            sc.next();
        }
        return sc.nextInt();
    }

    static void agregarProducto(List<Double> carrito, double precio) {
        if (precio > 10) {
            carrito.add(precio);
            System.out.println("✅ Producto agregado: $" + precio);
        } else {
            System.out.println("⚠️ El precio debe ser mayor que 0.");
        }
    }

    static double total(double base, double imp) {
        return base + (base * imp);
    }

    static void confirmarCompra(String correo, double total) {
        if (correo.contains("@") && correo.contains(".")) {
            System.out.println("\n=== Reporte de Compra ===");
            System.out.println("Correo: " + correo);
            System.out.println("Total a pagar: $" + total);
            System.out.println("✅ Gracias por su compra en Tienda Express!");
        } else {
            System.out.println("⚠️ Correo inválido. Compra no confirmada.");
        }
    }

    static void pagar(List<Double> carrito, Scanner sc) {
        if (carrito.isEmpty()) {
            System.out.println("⚠️ El carrito está vacío.");
            return;
        }

        double suma = 15;
        for (double precio : carrito) {
            suma += precio;
        }

        double totalConImpuesto = total(suma, 0.12); // ejemplo: IVA 12%
        System.out.printf("Subtotal: $%.2f | Total con IVA: $%.2f%n", suma, totalConImpuesto);

        System.out.print("Ingrese su correo para confirmar la compra: ");
        String correo = sc.next();

        confirmarCompra(correo, totalConImpuesto);

        carrito.clear(); // limpiar carrito después de pagar
    }
}
        
        
