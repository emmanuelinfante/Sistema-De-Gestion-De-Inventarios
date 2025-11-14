package interfaces;

/**
 * Interfaz Descuentable
 * Define el comportamiento necesario para aplicar descuentos a los productos.
 */
public interface Descuentable {

    /**
     * Aplica un descuento al precio del producto.
     * @param porcentaje Porcentaje de descuento a aplicar
     */
    void aplicarDescuento(double porcentaje);

    /**
     * Obtiene el precio final del producto después de aplicar un descuento.
     * @return Precio final
     */
    double obtenerPrecioFinal();
}
