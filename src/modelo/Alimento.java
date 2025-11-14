package modelo;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Clase Alimento
 * Representa un producto alimenticio en el inventario.
 * Hereda de Producto y añade atributos específicos como fecha de caducidad
 * y si requiere refrigeración. Incluye lógica para verificar si el producto está caducado.
 */
public class Alimento extends Producto {

    private LocalDate fechaCaducidad;
    private boolean refrigerado;

    /**
     * Constructor de la clase Alimento
     * @param id Identificador del producto
     * @param nombre Nombre del producto
     * @param precio Precio del producto
     * @param cantidad Stock disponible
     * @param fechaCaducidad Fecha de caducidad del alimento
     * @param refrigerado Indica si requiere refrigeración
     */
    public Alimento(String id, String nombre, double precio, int cantidad, LocalDate fechaCaducidad, boolean refrigerado) {
        super(id, nombre, precio, cantidad, "Alimentos");
        this.fechaCaducidad = fechaCaducidad;
        this.refrigerado = refrigerado;
    }

    @Override
    public double calcularValorTotal() {
        // Los alimentos próximos a caducar tienen un valor reducido
        double valorBase = precio * cantidad;
        if (estaPorCaducar()) {
            return valorBase * 0.7; // 30% de descuento si está por caducar
        }
        return valorBase;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("— Producto Alimento —");
        System.out.println(toString());
        System.out.println("Fecha de caducidad: " + fechaCaducidad);
        System.out.println("Refrigerado: " + (refrigerado ? "Sí" : "No"));
        System.out.println("Estado: " + obtenerEstadoCaducidad());
        System.out.println("Días para caducidad: " + diasHastaCaducidad() + "\n");
    }

    @Override
    public String obtenerDescripcionEspecifica() {
        return "Alimento" + (refrigerado ? " refrigerado" : "") + " con caducidad " + fechaCaducidad + ".";
    }

    /**
     * Verifica si el alimento ha caducado
     * @return true si está caducado, false en caso contrario
     */
    public boolean estaCaducado() {
        return LocalDate.now().isAfter(fechaCaducidad);
    }

    /**
     * Verifica si el alimento está próximo a caducar (menos de 7 días)
     * @return true si está por caducar, false en caso contrario
     */
    public boolean estaPorCaducar() {
        long diasRestantes = diasHastaCaducidad();
        return diasRestantes >= 0 && diasRestantes <= 7;
    }

    /**
     * Calcula los días restantes hasta la fecha de caducidad
     * @return Número de días hasta caducidad (negativo si ya caducó)
     */
    public long diasHastaCaducidad() {
        return ChronoUnit.DAYS.between(LocalDate.now(), fechaCaducidad);
    }

    /**
     * Obtiene una descripción del estado de caducidad
     * @return Descripción del estado
     */
    public String obtenerEstadoCaducidad() {
        if (estaCaducado()) {
            return "CADUCADO";
        } else if (estaPorCaducar()) {
            return "PRÓXIMO A CADUCAR";
        }
        return "VIGENTE";
    }

    @Override
    public boolean estaDisponible() {
        // Un alimento caducado no está disponible
        return super.estaDisponible() && !estaCaducado();
    }

    // Getters y setters específicos

    public LocalDate getFechaCaducidad() {
        return fechaCaducidad;
    }

    public void setFechaCaducidad(LocalDate fechaCaducidad) {
        this.fechaCaducidad = fechaCaducidad;
    }

    public boolean isRefrigerado() {
        return refrigerado;
    }

    public void setRefrigerado(boolean refrigerado) {
        this.refrigerado = refrigerado;
    }
}
