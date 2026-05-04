/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package src;

/**
 *
 * @author Erdene
 */
public class Nodo {
    int informacion;
    Nodo izq;
    Nodo der;
    
    public Nodo (int informacion){
        this.informacion = informacion;
        izq = der = null;
    }
}
