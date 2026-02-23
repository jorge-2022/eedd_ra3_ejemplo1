/**
 * 
 */
package org.lapaloma.eedd;

import org.lapaloma.eedd.vo.Desarrollador;
import org.lapaloma.eedd.vo.Empleado;
import org.lapaloma.eedd.vo.Gerente;

/**
 * @author Isidoro Nevares Martín (IES Virgen de la Paloma) Fecha: 2 febrero
 *         2026
 *
 */
public class AppPrincipal {

    /**
     * @param args
     */
    public static void main(String[] args) {
        // Creamos un empleado y lo mostramos
        Empleado empleado = new Empleado("Juan", "Desarrollo");
        empleado.mostrarDetalles();

        // Creamos un desarrollador y lo mostramos
        Desarrollador desarrollador = new Desarrollador(null, "Desarrollo", "Java");
        desarrollador.mostrarDetalles();

        // Creamos un gerente y lo mostramos
        Gerente gerente = new Gerente("Carlos", "Gerencia", "Desarrollo de Producto");
        gerente.mostrarDetalles();
        

    }

}
