package gestion;

import modelo.Producto;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase Inventario
 * Gestiona una colección de productos utilizando polimorfismo.
 * Permite agregar, eliminar, buscar y listar productos de diferentes tipos,
 * demostrando cómo el polimorfismo permite tratar objetos de distintas
 * subclases de manera uniforme.
 */
public class Inventario {

    private List<Producto> productos;

    /**
     * Constructor de la clase Inventario
     * Inicializa la lista de productos vacía
     */
    public Inventario() {
        this.productos = new ArrayList<>();
    }

    /**
     * Agrega un producto al inventario
     * Gracias al polimorfismo, puede recibir cualquier subclase de Producto
     * @param producto Producto a agregar (Electrónico, Alimento o Ropa)
     */
    public void agregarProducto(Producto producto) {
        if (buscarProductoPorId(producto.getId()) != null) {
            System.out.println("✗ Ya existe un producto con el ID: " + producto.getId());
            return;
        }
        productos.add(producto);
        System.out.println("✓ Producto agregado al inventario: " + producto.getNombre());
    }

    /**
     * Elimina un producto del inventario por su ID
     * @param id Identificador del producto a eliminar
     * @return true si se eliminó, false en caso contrario
     */
    public boolean eliminarProducto(String id) {
        Producto producto = buscarProductoPorId(id);
        if (producto != null) {
            productos.remove(producto);
            System.out.println("✓ Producto eliminado: " + producto.getNombre());
            return true;
        }
        System.out.println("✗ No se encontró producto con ID: " + id);
        return false;
    }

    /**
     * Busca un producto por su ID
     * El polimorfismo permite retornar cualquier tipo de producto
     * @param id Identificador del producto
     * @return Producto encontrado o null si no existe
     */
    public Producto buscarProductoPorId(String id) {
        for (Producto producto : productos) {
            if (producto.getId().equals(id)) {
                return producto;
            }
        }
        return null;
    }

    /**
     * Lista todos los productos del inventario
     * Demuestra polimorfismo al llamar métodos de la clase base en objetos de diferentes tipos
     */
    public void listarProductos() {
        if (productos.isEmpty()) {
            System.out.println("El inventario está vacío.\n");
            return;
        }

        System.out.println("\n═══════════════════════════════════════════════════════════════");
        System.out.println("                    LISTADO DE PRODUCTOS                      ");
        System.out.println("═══════════════════════════════════════════════════════════════\n");

        for (Producto producto : productos) {
            // Polimorfismo en acción: cada producto llama su propia implementación de mostrarInformacion()
            producto.mostrarInformacion();
        }
    }

    /**
     * Calcula el valor total del inventario
     * Demuestra polimorfismo al llamar calcularValorTotal() de cada producto
     * @return Valor total sumando todos los productos
     */
    public double calcularValorTotalInventario() {
        double total = 0.0;
        for (Producto producto : productos) {
            // Polimorfismo: cada producto calcula su valor de forma específica
            total += producto.calcularValorTotal();
        }
        return total;
    }

    /**
     * Filtra productos por categoría
     * @param categoria Categoría a filtrar
     * @return Lista de productos de la categoría especificada
     */
    public List<Producto> filtrarPorCategoria(String categoria) {
        List<Producto> productosFiltrados = new ArrayList<>();
        for (Producto producto : productos) {
            if (producto.getCategoria().equalsIgnoreCase(categoria)) {
                productosFiltrados.add(producto);
            }
        }
        return productosFiltrados;
    }

    /**
     * Lista productos disponibles (con stock mayor a 0)
     */
    public void listarProductosDisponibles() {
        System.out.println("\n--- Productos Disponibles ---");
        boolean hayDisponibles = false;

        for (Producto producto : productos) {
            if (producto.estaDisponible()) {
                System.out.println(producto.toString());
                hayDisponibles = true;
            }
        }

        if (!hayDisponibles) {
            System.out.println("No hay productos disponibles en inventario.");
        }
        System.out.println();
    }

    /**
     * Muestra estadísticas del inventario
     */
    public void mostrarEstadisticas() {
        System.out.println("\n═══════════════════════════════════════════════════════════════");
        System.out.println("                  ESTADÍSTICAS DE INVENTARIO                   ");
        System.out.println("═══════════════════════════════════════════════════════════════");
        System.out.println("Total de productos registrados: " + productos.size());

        int disponibles = 0;
        for (Producto producto : productos) {
            if (producto.estaDisponible()) {
                disponibles++;
            }
        }

        System.out.println("Productos disponibles: " + disponibles);
        System.out.println("Productos sin stock: " + (productos.size() - disponibles));

        System.out.println("\nProductos por categoría:");
        List<Producto> electronicos = filtrarPorCategoria("Electrónicos");
        List<Producto> alimentos = filtrarPorCategoria("Alimentos");
        List<Producto> ropa = filtrarPorCategoria("Ropa");

        System.out.println("  - Electrónicos: " + electronicos.size());
        System.out.println("  - Alimentos: " + alimentos.size());
        System.out.println("  - Ropa: " + ropa.size());

        System.out.println("\nValor total del inventario: $" + String.format("%.2f", calcularValorTotalInventario()));
        System.out.println("═══════════════════════════════════════════════════════════════\n");
    }

    /**
     * Obtiene la lista de productos
     * @return Lista de productos
     */
    public List<Producto> getProductos() {
        return productos;
    }
}
