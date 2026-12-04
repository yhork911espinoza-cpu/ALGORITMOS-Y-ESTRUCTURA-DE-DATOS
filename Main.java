package com.grifo.arboles;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        ArbolSurtidoresBinario surtidores = new ArbolSurtidoresBinario();
        ArbolVentasABB ventas = new ArbolVentasABB();
        ArbolClientesAVL clientes = new ArbolClientesAVL();

        cargarDatosIniciales(surtidores, ventas, clientes);

        try (Scanner scanner = new Scanner(System.in)) {
            int opcion;
            do {
                System.out.println("\n=== SISTEMA DE GRIFO - ESTRUCTURAS DE ÁRBOLES ===");
                System.out.println("1. Ver recorridos de Surtidores (Árbol Binario)");
                System.out.println("2. Buscar o eliminar Surtidor (Árbol Binario)");
                System.out.println("3. Ver / Insertar / Eliminar Ventas (ABB)");
                System.out.println("4. Ver / Insertar / Eliminar Clientes (AVL con rotaciones)");
                System.out.println("0. Salir");
                System.out.print("Seleccione una opción: ");

                while (!scanner.hasNextInt()) {
                    System.out.print("Ingrese un número válido: ");
                    scanner.next();
                }
                opcion = scanner.nextInt();
                scanner.nextLine();

                switch (opcion) {
                    case 1 -> mostrarRecorridosSurtidores(surtidores);
                    case 2 -> gestionarSurtidor(surtidores, scanner);
                    case 3 -> gestionarVentas(ventas, scanner);
                    case 4 -> gestionarClientesAVL(clientes, scanner);
                    case 0 -> System.out.println("Saliendo del sistema...");
                    default -> System.out.println("Opción no válida.");
                }
            } while (opcion != 0);
        }
    }

    private static void cargarDatosIniciales(
            ArbolSurtidoresBinario surtidores,
            ArbolVentasABB ventas,
            ArbolClientesAVL clientes) {

        surtidores.insertarPorNivel(1, "Gasolina 90");
        surtidores.insertarPorNivel(2, "Gasolina 95");
        surtidores.insertarPorNivel(3, "Diésel DB5");
        surtidores.insertarPorNivel(4, "GLP");
        surtidores.insertarPorNivel(5, "Gasolina 97");
        surtidores.insertarPorNivel(6, "Diésel DB5");

        ventas.insertar(500, 180.00, 10.0);
        ventas.insertar(300, 90.00, 5.0);
        ventas.insertar(700, 270.00, 15.0);
        ventas.insertar(200, 54.00, 3.0);
        ventas.insertar(400, 126.00, 7.0);
        ventas.insertar(600, 216.00, 12.0);
        ventas.insertar(800, 360.00, 20.0);

        // Inserciones secuenciales que fuerzan rotaciones en el AVL
        clientes.insertar(10, "V4A-101");
        clientes.insertar(20, "X2B-202");
        clientes.insertar(30, "Z9C-303"); // Fuerza rotación simple izquierda (RR)
        clientes.insertar(40, "M1D-404");
        clientes.insertar(50, "P7E-505"); // Fuerza rebalanceo en cascada
        clientes.insertar(25, "K3F-606"); // Fuerza rotación doble RL/LR según rama
    }

    private static void mostrarRecorridosSurtidores(ArbolSurtidoresBinario surtidores) {
        System.out.print("Inorden:     ");
        surtidores.recorridoInorden();
        System.out.print("Preorden:    ");
        surtidores.recorridoPreorden();
        System.out.print("Postorden:   ");
        surtidores.recorridoPostorden();
        System.out.print("Por niveles: ");
        surtidores.recorridoPorNiveles();
    }

    private static void gestionarSurtidor(ArbolSurtidoresBinario surtidores, Scanner scanner) {
        System.out.print("Ingrese código de surtidor: ");
        int codigo = scanner.nextInt();
        scanner.nextLine();

        System.out.print("¿(B)uscar o (E)liminar? ");
        String acc = scanner.nextLine().trim().toUpperCase();

        if ("B".equals(acc)) {
            ArbolSurtidoresBinario.NodoSurtidor encontrado = surtidores.buscar(codigo);
            System.out.println(encontrado != null ? "Encontrado: " + encontrado : "No existe ese surtidor.");
        } else if ("E".equals(acc)) {
            boolean eliminado = surtidores.eliminar(codigo);
            System.out.println(eliminado ? "Surtidor eliminado. Nuevo orden por niveles:" : "No se encontró el surtidor.");
            if (eliminado) {
                surtidores.recorridoPorNiveles();
            }
        }
    }

    private static void gestionarVentas(ArbolVentasABB ventas, Scanner scanner) {
        System.out.println("Ventas actuales (Inorden por ID): ");
        ventas.imprimirInorden();
        System.out.print("¿(I)nsertar, (B)uscar o (E)liminar? ");
        String acc = scanner.nextLine().trim().toUpperCase();

        if ("I".equals(acc)) {
            System.out.print("ID Venta: ");
            int id = scanner.nextInt();
            System.out.print("Monto (S/): ");
            double monto = scanner.nextDouble();
            System.out.print("Galones: ");
            double gal = scanner.nextDouble();
            scanner.nextLine();
            ventas.insertar(id, monto, gal);
        } else if ("B".equals(acc)) {
            System.out.print("ID Venta a buscar: ");
            int id = scanner.nextInt();
            scanner.nextLine();
            ArbolVentasABB.NodoVenta v = ventas.buscar(id);
            System.out.println(v != null ? v : "Venta no encontrada.");
        } else if ("E".equals(acc)) {
            System.out.print("ID Venta a eliminar: ");
            int id = scanner.nextInt();
            scanner.nextLine();
            ventas.eliminar(id);
        }

        System.out.print("Ventas actualizadas (Inorden): ");
        ventas.imprimirInorden();
    }

    private static void gestionarClientesAVL(ArbolClientesAVL clientes, Scanner scanner) {
        System.out.print("AVL Inorden:  ");
        clientes.imprimirInorden();
        System.out.print("AVL Preorden: ");
        clientes.imprimirPreorden();

        System.out.print("¿(I)nsertar, (B)uscar o (E)liminar? ");
        String acc = scanner.nextLine().trim().toUpperCase();

        if ("I".equals(acc)) {
            System.out.print("Código Cliente: ");
            int cod = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Placa del vehículo: ");
            String placa = scanner.nextLine().trim();
            clientes.insertar(cod, placa);
        } else if ("B".equals(acc)) {
            System.out.print("Código Cliente a buscar: ");
            int cod = scanner.nextInt();
            scanner.nextLine();
            ArbolClientesAVL.NodoCliente c = clientes.buscar(cod);
            System.out.println(c != null ? c : "Cliente no encontrado.");
        } else if ("E".equals(acc)) {
            System.out.print("Código Cliente a eliminar: ");
            int cod = scanner.nextInt();
            scanner.nextLine();
            clientes.eliminar(cod);
        }

        System.out.print("AVL tras operación (Inorden):  ");
        clientes.imprimirInorden();
        System.out.print("AVL tras operación (Preorden): ");
        clientes.imprimirPreorden();
    }
}
