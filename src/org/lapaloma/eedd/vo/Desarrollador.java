/**
 * 
 */
package org.lapaloma.eedd.vo;

/** 
* @author Isidoro Nevares Martín (IES Virgen de la Paloma)
* Fecha: 2 febrero 2026
*
*/
public class Desarrollador extends Empleado{
	// Atributo específico para Desarrollador
    private String lenguaje;

    /**
     * 
     * @param nombre
     * @param departamento
     * @param lenguaje
     */
    public Desarrollador(String nombre, String departamento, String lenguaje) {
        super(nombre, departamento);
        this.lenguaje = lenguaje;
    }

    /**
     * Método público para mostrar los detalles del desarrollador.
     */
    public void mostrarDetalles() {
        super.imprimirDetalles(); // Llamada al método protegido imprimirDetalles de la clase base
        System.out.println("Lenguaje: " + lenguaje);
        System.out.println("--------------------------------------------------");        
    }
}
