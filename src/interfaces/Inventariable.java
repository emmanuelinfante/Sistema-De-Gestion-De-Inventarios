package interfaces;

/**
 * Interfaz Inventariable
 * Define el contrato para la gestión de inventario de productos.
 * Los productos que implementen esta interfaz deben proporcionar
 * funcionalidad para controlar el stock disponible.
 */
public interface Inventariable {
    
    /**
     * Agrega unidades al stock del producto
     * @param cantidad Número de unidades a agregar
     */
    void agregarStock(int cantidad);
    
    /**
     * Reduce unidades del stock del producto
     * @param cantidad Número de unidades a reducir
     * @return true si se pudo reducir el stock, false en caso contrario
     */
    boolean reducirStock(int cantidad);
    
    /**
     * Verifica si el producto está disponible en stock
     * @return true si hay unidades disponibles, false en caso contrario
     */
    boolean estaDisponible();
    
    /**
     * Obtiene la cantidad actual en stock
     * @return Cantidad disponible en inventario
     */
    int obtenerCantidadStock();
}
