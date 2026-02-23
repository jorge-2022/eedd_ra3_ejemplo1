/**
 * 
 */
package org.lapaloma.eedd.vo;

import java.util.Random;

/**
 * @author Isidoro Nevares Martín (IES Virgen de la Paloma) 
 * Fecha: 2 febrero 2026
 *
 */
public class Empleado {
    protected int idEmpleado;
    protected String nombreEmpleado;
    protected String departamento;

    /**
     * 
     * @param nombre
     * @param departamento
     */
    public Empleado(String nombre, String departamento) {
        this.idEmpleado = new Random().nextInt(1000);
        this.nombreEmpleado = nombre;
        this.departamento = departamento;
    }

    /**
     * Método protegido para mostrar los detalles del desarrollador
     */
    protected void imprimirDetalles() {
        System.out.println("El empleado con ID " + this.idEmpleado + " se llama " + this.nombreEmpleado.toUpperCase()
                + " y pertence al departamento " + this.departamento);
    }


    /**
     * Método público para mostrar los detalles del desarrollador
     */
    public void mostrarDetalles() {
        imprimirDetalles(); // Llamada al método protegido imprimirDetalles
        System.out.println("--------------------------------------------------");
    }
    
    public double calcularBonus(int porcentaje) {
        return (1000 / porcentaje) * 1.5;
    }
}
