package modelo;

import interfaces.Inventariable;

/**
 * Clase abstracta Producto
 * Define las propiedades y comportamientos comunes a todos los productos del inventario.
 * Esta clase implementa el polimorfismo permitiendo que diferentes tipos de productos
 * compartan una interfaz común mientras mantienen comportamientos específicos.
 */
public abstract class Producto implements Inventariable {
    
    // Atributos comunes a todos los productos
    protected String id;
    protected String nombre;
    protected double precio;
    protected int cantidad;
    protected String categoria;
    
    /**
     * Constructor de la clase Producto
     * @param id Identificador único del producto
     * @param nombre Nombre del producto
     * @param precio Precio unitario del producto
     * @param cantidad Cantidad inicial en inventario
     * @param categoria Categoría del producto
     */
    public Producto(String id, String nombre, double precio, int cantidad, String categoria) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
        this.categoria = categoria;
    }
    
    // Métodos abstractos que deben implementar las subclases
    
    /**
     * Calcula el valor total del inventario de este producto
     * @return Valor total (precio * cantidad)
     */
    public abstract double calcularValorTotal();
    
    /**
     * Muestra la información específica del producto
     * Cada subclase proporciona su propia implementación
     */
    public abstract void mostrarInformacion();
    
    /**
     * Obtiene una descripción específica del producto
     * @return Descripción del producto
     */
    public abstract String obtenerDescripcionEspecifica();
    
    // Implementación de la interfaz Inventariable
    
    @Override
    public void agregarStock(int cantidad) {
        if (cantidad > 0) {
            this.cantidad += cantidad;
            System.out.println("✓ Se agregaron " + cantidad + " unidades de " + nombre);
        }
    }
    
    @Override
    public boolean reducirStock(int cantidad) {
        if (cantidad > 0 && this.cantidad >= cantidad) {
            this.cantidad -= cantidad;
            System.out.println("✓ Se redujeron " + cantidad + " unidades de " + nombre);
            return true;
        } else {
            System.out.println("✗ Stock insuficiente de " + nombre);
            return false;
        }
    }
    
    @Override
    public boolean estaDisponible() {
        return cantidad > 0;
    }
    
    @Override
    public int obtenerCantidadStock() {
        return cantidad;
    }
    
    // Getters y Setters
    
    public String getId() {
        return id;
    }
    
    public void setId(String id) {
        this.id = id;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public double getPrecio() {
        return precio;
    }
    
    public void setPrecio(double precio) {
        this.precio = precio;
    }
    
    public int getCantidad() {
        return cantidad;
    }
    
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
    
    public String getCategoria() {
        return categoria;
    }
    
    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
    
    /**
     * Método toString para representación del objeto
     */
    @Override
    public String toString() {
        return String.format("ID: %s | Nombre: %s | Precio: $%.2f | Stock: %d", 
                           id, nombre, precio, cantidad);
    }
}
