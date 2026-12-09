/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.calculadorainterfazfxml.modelo.objeto;

/**
 *
 * @author EQUIPO
 */
public class Operacion {
    private float numUno;
    private float numDos;
    
    public Operacion(){
    
    }

    public Operacion(float numUno, float numDos) {
        this.numUno = numUno;
        this.numDos = numDos;
    }

    public float getNumUno() {
        return numUno;
    }

    public void setNumUno(float numUno) {
        this.numUno = numUno;
    }

    public float getNumDos() {
        return numDos;
    }

    public void setNumDos(float numDos) {
        this.numDos = numDos;
    }
}
