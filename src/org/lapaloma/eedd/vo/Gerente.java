/**
 * 
 */
package org.lapaloma.eedd.vo;

/** 
* @author Isidoro Nevares Martín (IES Virgen de la Paloma)
* Fecha: 2 febrero 2026
*
*/
public class Gerente extends Empleado{

    // Atributo específico para Gerente
    private String areaResponsabilidad;

    /**
     * 
     * @param nombre
     * @param departamento
     * @param areaResponsabilidad
     */
    public Gerente(String nombre, String departamento, String areaResponsabilidad) {
        super(nombre, departamento);
        this.areaResponsabilidad = areaResponsabilidad;
    }

    /**
     * Método público para mostrar los detalles del gerente 
     */
    public void mostrarDetalles() {
        super.imprimirDetalles(); // Llamada al método imprimirDetalles de la clase base
        System.out.println("Área de responsabilidad: " + this.areaResponsabilidad);
        System.out.println("--------------------------------------------------");
    }
    
    @Override
    public String toString() {
        return "Gerente [areaResponsabilidad=" + areaResponsabilidad + ", nombreEmpleado=" + nombreEmpleado
                + ", departamento=" + departamento + "]";
    }

}
