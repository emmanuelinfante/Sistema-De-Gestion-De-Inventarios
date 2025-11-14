package aplicacion;

import gestion.Inventario;
import modelo.*;
import interfaces.Descuentable;

import java.time.LocalDate;
import java.util.Scanner;

/**
 * Clase SistemaInventario
 * Programa principal que demuestra el uso de polimorfismo en el sistema de gestión de inventarios.
 * 
 * Este sistema implementa:
 * - Polimorfismo: Uso de referencias de tipo Producto para manejar objetos de diferentes tipos
 * - Herencia: Electrónico, Alimento y Ropa heredan de Producto
 * - Interfaces: Implementación de Inventariable y Descuentable
 * - Clases Abstractas: Producto define el comportamiento común con métodos abstractos
 */
public class SistemaInventario {

    private static Inventario inventario = new Inventario();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("═══════════════════════════════════════════════════════════════");
        System.out.println("         SISTEMA DE GESTIÓN DE INVENTARIOS CON POLIMORFISMO   ");
        System.out.println("═══════════════════════════════════════════════════════════════\n");

        // Cargar datos de ejemplo para demostrar el polimorfismo
        cargarDatosEjemplo();

        boolean salir = false;

        while (!salir) {
            mostrarMenu();
            int opcion = leerOpcion();

            switch (opcion) {
                case 1:
                    agregarProductoManual();
                    break;
                case 2:
                    inventario.listarProductos();
                    break;
                case 3:
                    buscarProducto();
                    break;
                case 4:
                    eliminarProducto();
                    break;
                case 5:
                    gestionarStock();
                    break;
                case 6:
                    aplicarDescuentos();
                    break;
                case 7:
                    inventario.listarProductosDisponibles();
                    break;
                case 8:
                    inventario.mostrarEstadisticas();
                    break;
                case 9:
                    demostrarPolimorfismo();
                    break;
                case 0:
                    System.out.println("\n¡Gracias por usar el Sistema de Inventarios!");
                    salir = true;
                    break;
                default:
                    System.out.println("Opción inválida. Intente nuevamente.\n");
            }
        }

        scanner.close();
    }

    /**
     * Muestra el menú principal del sistema
     */
    private static void mostrarMenu() {
        System.out.println("═══════════════════════════════════════════════════════════════");
        System.out.println("                          MENÚ PRINCIPAL                       ");
        System.out.println("═══════════════════════════════════════════════════════════════");
        System.out.println("1. Agregar producto");
        System.out.println("2. Listar todos los productos");
        System.out.println("3. Buscar producto por ID");
        System.out.println("4. Eliminar producto");
        System.out.println("5. Gestionar stock (agregar/reducir)");
        System.out.println("6. Aplicar descuentos");
        System.out.println("7. Listar productos disponibles");
        System.out.println("8. Ver estadísticas del inventario");
        System.out.println("9. Demostrar polimorfismo");
        System.out.println("0. Salir");
        System.out.println("═══════════════════════════════════════════════════════════════");
        System.out.print("Seleccione una opción: ");
    }

    /**
     * Lee la opción del usuario
     */
    private static int leerOpcion() {
        try {
            int opcion = Integer.parseInt(scanner.nextLine());
            System.out.println();
            return opcion;
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    /**
     * Carga datos de ejemplo para demostrar el sistema
     * Demuestra cómo diferentes tipos de productos pueden ser manejados polimórficamente
     */
    private static void cargarDatosEjemplo() {
        System.out.println("Cargando datos de ejemplo...\n");

        // Crear productos electrónicos
        Electronico laptop = new Electronico("E001", "Laptop Dell XPS 15", 1200.00, 5, "Dell", 24);
        Electronico smartphone = new Electronico("E002", "iPhone 14 Pro", 999.99, 10, "Apple", 12);
        Electronico tablet = new Electronico("E003", "Samsung Galaxy Tab", 450.00, 8, "Samsung", 12);

        // Crear productos alimenticios
        Alimento leche = new Alimento("A001", "Leche Entera 1L", 2.50, 30, LocalDate.now().plusDays(5), true);
        Alimento cereal = new Alimento("A002", "Cereal Integral", 4.99, 20, LocalDate.now().plusMonths(6), false);
        Alimento yogurt = new Alimento("A003", "Yogurt Natural", 1.99, 15, LocalDate.now().plusDays(10), true);

        // Crear productos de ropa
        Ropa camiseta = new Ropa("R001", "Camiseta Deportiva", 25.00, 50, "M", "Algodón", "Verano");
        Ropa jeans = new Ropa("R002", "Jeans Clásicos", 45.00, 30, "32", "Denim", "Todo año");
        Ropa chaqueta = new Ropa("R003", "Chaqueta de Invierno", 89.99, 15, "L", "Poliéster", "Invierno");

        // Agregar productos al inventario - Polimorfismo en acción
        // Aunque son de diferentes tipos, todos son tratados como Producto
        inventario.agregarProducto(laptop);
        inventario.agregarProducto(smartphone);
        inventario.agregarProducto(tablet);
        inventario.agregarProducto(leche);
        inventario.agregarProducto(cereal);
        inventario.agregarProducto(yogurt);
        inventario.agregarProducto(camiseta);
        inventario.agregarProducto(jeans);
        inventario.agregarProducto(chaqueta);

        // Aplicar algunos descuentos
        laptop.aplicarDescuento(10);
        camiseta.aplicarDescuento(20);

        System.out.println("✓ Datos de ejemplo cargados exitosamente.\n");
    }

    /**
     * Permite agregar un producto manualmente
     */
    private static void agregarProductoManual() {
        System.out.println("--- Agregar Nuevo Producto ---");
        System.out.println("Seleccione el tipo de producto:");
        System.out.println("1. Electrónico");
        System.out.println("2. Alimento");
        System.out.println("3. Ropa");
        System.out.print("Opción: ");

        int tipo = leerOpcion();

        System.out.print("ID: ");
        String id = scanner.nextLine();
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Precio: ");
        double precio = Double.parseDouble(scanner.nextLine());
        System.out.print("Cantidad: ");
        int cantidad = Integer.parseInt(scanner.nextLine());

        Producto producto = null;

        try {
            switch (tipo) {
                case 1:
                    System.out.print("Marca: ");
                    String marca = scanner.nextLine();
                    System.out.print("Garantía (meses): ");
                    int garantia = Integer.parseInt(scanner.nextLine());
                    producto = new Electronico(id, nombre, precio, cantidad, marca, garantia);
                    break;
                case 2:
                    System.out.print("Días hasta caducidad: ");
                    int dias = Integer.parseInt(scanner.nextLine());
                    System.out.print("¿Refrigerado? (s/n): ");
                    boolean refrigerado = scanner.nextLine().equalsIgnoreCase("s");
                    producto = new Alimento(id, nombre, precio, cantidad, LocalDate.now().plusDays(dias), refrigerado);
                    break;
                case 3:
                    System.out.print("Talla: ");
                    String talla = scanner.nextLine();
                    System.out.print("Material: ");
                    String material = scanner.nextLine();
                    System.out.print("Temporada: ");
                    String temporada = scanner.nextLine();
                    producto = new Ropa(id, nombre, precio, cantidad, talla, material, temporada);
                    break;
                default:
                    System.out.println("Tipo de producto inválido.\n");
                    return;
            }

            if (producto != null) {
                inventario.agregarProducto(producto);
            }
        } catch (Exception e) {
            System.out.println("✗ Error al crear el producto: " + e.getMessage() + "\n");
        }
    }

    /**
     * Busca y muestra un producto específico
     */
    private static void buscarProducto() {
        System.out.print("Ingrese el ID del producto: ");
        String id = scanner.nextLine();

        Producto producto = inventario.buscarProductoPorId(id);
        if (producto != null) {
            System.out.println("\nProducto encontrado:");
            producto.mostrarInformacion();
        } else {
            System.out.println("✗ Producto no encontrado.\n");
        }
    }

    /**
     * Elimina un producto del inventario
     */
    private static void eliminarProducto() {
        System.out.print("Ingrese el ID del producto a eliminar: ");
        String id = scanner.nextLine();
        inventario.eliminarProducto(id);
        System.out.println();
    }

    /**
     * Gestiona el stock de un producto (agregar o reducir)
     */
    private static void gestionarStock() {
        System.out.print("Ingrese el ID del producto: ");
        String id = scanner.nextLine();

        Producto producto = inventario.buscarProductoPorId(id);
        if (producto == null) {
            System.out.println("✗ Producto no encontrado.\n");
            return;
        }

        System.out.println("Stock actual: " + producto.getCantidad());
        System.out.println("1. Agregar stock");
        System.out.println("2. Reducir stock");
        System.out.print("Opción: ");

        int opcion = leerOpcion();
        System.out.print("Cantidad: ");
        int cantidad = Integer.parseInt(scanner.nextLine());

        if (opcion == 1) {
            producto.agregarStock(cantidad);
        } else if (opcion == 2) {
            producto.reducirStock(cantidad);
        } else {
            System.out.println("Opción inválida.");
        }
        System.out.println();
    }

    /**
     * Aplica descuentos a productos que implementan la interfaz Descuentable
     * Demuestra el uso de interfaces y polimorfismo
     */
    private static void aplicarDescuentos() {
        System.out.print("Ingrese el ID del producto: ");
        String id = scanner.nextLine();

        Producto producto = inventario.buscarProductoPorId(id);
        if (producto == null) {
            System.out.println("✗ Producto no encontrado.\n");
            return;
        }

        // Verificar si el producto implementa la interfaz Descuentable
        if (producto instanceof Descuentable) {
            System.out.print("Ingrese el porcentaje de descuento: ");
            double porcentaje = Double.parseDouble(scanner.nextLine());

            Descuentable productoConDescuento = (Descuentable) producto;
            productoConDescuento.aplicarDescuento(porcentaje);
            System.out.println("✓ Descuento aplicado exitosamente.");
            System.out.println("Precio final: $" + String.format("%.2f", productoConDescuento.obtenerPrecioFinal()) + "\n");
        } else {
            System.out.println("✗ Este tipo de producto no admite descuentos.\n");
        }
    }

    /**
     * Demuestra explícitamente el uso de polimorfismo en el sistema
     * Muestra cómo diferentes objetos responden de manera diferente al mismo método
     */
    private static void demostrarPolimorfismo() {
        System.out.println("\n═══════════════════════════════════════════════════════════════");
        System.out.println("              DEMOSTRACIÓN DE POLIMORFISMO                     ");
        System.out.println("═══════════════════════════════════════════════════════════════\n");

        System.out.println("El polimorfismo permite que diferentes tipos de productos");
        System.out.println("respondan de manera específica a los mismos métodos.\n");

        // Crear un array de productos (diferentes tipos)
        Producto[] productosDemo = new Producto[3];
        productosDemo[0] = new Electronico("DEMO1", "Smartwatch", 199.99, 5, "Xiaomi", 12);
        productosDemo[1] = new Alimento("DEMO2", "Pan Integral", 3.50, 20, LocalDate.now().plusDays(3), false);
        productosDemo[2] = new Ropa("DEMO3", "Sudadera", 35.00, 12, "L", "Algodón", "Otoño");

        // Aplicar descuento a los que implementan Descuentable
        ((Descuentable) productosDemo[0]).aplicarDescuento(15);
        ((Descuentable) productosDemo[2]).aplicarDescuento(25);

        System.out.println(">>> Mismo método, diferente comportamiento <<<\n");

        for (int i = 0; i < productosDemo.length; i++) {
            System.out.println("Producto " + (i + 1) + ":");

            // Polimorfismo: el mismo método mostrarInformacion() se comporta diferente
            productosDemo[i].mostrarInformacion();

            // Polimorfismo: calcularValorTotal() se calcula diferente según el tipo
            System.out.println("Valor total en inventario: $" + 
                             String.format("%.2f", productosDemo[i].calcularValorTotal()));

            // Polimorfismo: obtenerDescripcionEspecifica() retorna información específica
            System.out.println("Descripción: " + productosDemo[i].obtenerDescripcionEspecifica());
            System.out.println("─────────────────────────────────────────────────────────────\n");
        }

        System.out.println("Como se puede observar, aunque todos son de tipo Producto,");
        System.out.println("cada uno ejecuta su propia versión de los métodos.");
        System.out.println("Esto es POLIMORFISMO en acción.\n");
    }
}
