/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.calculadorainterfazfxml.controlador.modelo;

import ec.edu.espoch.calculadorainterfazfxml.controlador.interfaz.InterfazPrincipalController;
import ec.edu.espoch.calculadorainterfazfxml.modelo.implementacion.Operaciones;
import ec.edu.espoch.calculadorainterfazfxml.modelo.interfaz.InterfazOperacion;
import ec.edu.espoch.calculadorainterfazfxml.modelo.objeto.Operacion;

public class ControladorOperaciones {

    public String controlarOperacion(String one, String two) {
        InterfazPrincipalController controladorInterface = new InterfazPrincipalController();
        try {

            float numUno = Float.parseFloat(one);
            float numDos = Float.parseFloat(two);

            Operacion operacion = new Operacion(numUno, numDos);
            InterfazOperacion interfazOperacion = new Operaciones();
            float sumar=interfazOperacion.sumar(operacion);
            String resultado= String.valueOf(sumar);
            return resultado;

        } catch (Exception e) {
            // vista.mostrarError();
            
            return "Error...";
        }

    }
}
