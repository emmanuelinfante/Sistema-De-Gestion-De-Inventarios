package modelo;

import interfaces.Descuentable;

/**
 * Clase Electronico
 * Representa un producto del tipo electrónico dentro del inventario.
 * Hereda de Producto y agrega atributos específicos como la marca y la garantía.
 * Implementa la interfaz Descuentable permitiendo aplicar descuentos personalizados.
 */
public class Electronico extends Producto implements Descuentable {

    private String marca;
    private int garantiaMeses;
    private double porcentajeDescuento;

    /**
     * Constructor de la clase Electronico
     * @param id Identificador del producto
     * @param nombre Nombre del producto
     * @param precio Precio base
     * @param cantidad Stock inicial
     * @param marca Marca del producto electrónico
     * @param garantiaMeses Meses de garantía ofrecida
     */
    public Electronico(String id, String nombre, double precio, int cantidad, String marca, int garantiaMeses) {
        super(id, nombre, precio, cantidad, "Electrónicos");
        this.marca = marca;
        this.garantiaMeses = garantiaMeses;
        this.porcentajeDescuento = 0.0;
    }

    @Override
    public double calcularValorTotal() {
        return obtenerPrecioFinal() * cantidad;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("— Producto Electrónico —");
        System.out.println(toString());
        System.out.println("Marca: " + marca);
        System.out.println("Garantía: " + garantiaMeses + " meses");
        System.out.println("Precio final con descuento: $" + String.format("%.2f", obtenerPrecioFinal()));
        System.out.println("Descuento aplicado: " + porcentajeDescuento + "%\n");
    }

    @Override
    public String obtenerDescripcionEspecifica() {
        return "Electrónico marca " + marca + " con " + garantiaMeses + " meses de garantía.";
    }

    @Override
    public void aplicarDescuento(double porcentaje) {
        if (porcentaje < 0) {
            throw new IllegalArgumentException("El descuento no puede ser negativo");
        }
        this.porcentajeDescuento = Math.min(porcentaje, 70.0); // Limitar para evitar descuentos extremos
    }

    @Override
    public double obtenerPrecioFinal() {
        return precio - (precio * (porcentajeDescuento / 100));
    }

    // Getters y setters específicos

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public int getGarantiaMeses() {
        return garantiaMeses;
    }

    public void setGarantiaMeses(int garantiaMeses) {
        this.garantiaMeses = garantiaMeses;
    }

    public double getPorcentajeDescuento() {
        return porcentajeDescuento;
    }
}
