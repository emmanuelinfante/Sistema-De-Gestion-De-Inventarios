package modelo;

import interfaces.Descuentable;

/**
 * Clase Ropa
 * Representa prendas de vestir dentro del inventario.
 * Hereda de Producto e implementa Descuentable para manejar promociones por temporada.
 */
public class Ropa extends Producto implements Descuentable {

    private String talla;
    private String material;
    private String temporada;
    private double porcentajeDescuento;

    /**
     * Constructor de la clase Ropa
     * @param id Identificador del producto
     * @param nombre Nombre de la prenda
     * @param precio Precio base
     * @param cantidad Stock disponible
     * @param talla Talla de la prenda
     * @param material Material principal
     * @param temporada Temporada (verano, invierno, etc.)
     */
    public Ropa(String id, String nombre, double precio, int cantidad, String talla, String material, String temporada) {
        super(id, nombre, precio, cantidad, "Ropa");
        this.talla = talla;
        this.material = material;
        this.temporada = temporada;
        this.porcentajeDescuento = 0.0;
    }

    @Override
    public double calcularValorTotal() {
        return obtenerPrecioFinal() * cantidad;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("— Producto Ropa —");
        System.out.println(toString());
        System.out.println("Talla: " + talla);
        System.out.println("Material: " + material);
        System.out.println("Temporada: " + temporada);
        System.out.println("Precio final con descuento: $" + String.format("%.2f", obtenerPrecioFinal()));
        System.out.println("Descuento aplicado: " + porcentajeDescuento + "%\n");
    }

    @Override
    public String obtenerDescripcionEspecifica() {
        return "Prenda de " + material + " talla " + talla + " para temporada de " + temporada + ".";
    }

    @Override
    public void aplicarDescuento(double porcentaje) {
        if (porcentaje < 0) {
            throw new IllegalArgumentException("El descuento no puede ser negativo");
        }
        this.porcentajeDescuento = Math.min(porcentaje, 50.0); // Limite para prendas
    }

    @Override
    public double obtenerPrecioFinal() {
        return precio - (precio * (porcentajeDescuento / 100));
    }

    // Getters y setters específicos

    public String getTalla() {
        return talla;
    }

    public void setTalla(String talla) {
        this.talla = talla;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public String getTemporada() {
        return temporada;
    }

    public void setTemporada(String temporada) {
        this.temporada = temporada;
    }

    public double getPorcentajeDescuento() {
        return porcentajeDescuento;
    }
}
