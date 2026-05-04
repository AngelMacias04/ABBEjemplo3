/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package src;

/**
 *
 * @author Erdene
 */
public class DuplicadoException extends Exception{

    public DuplicadoException() {
    }
    //Super envia el mensaje a la clase padre en este caso Exception
    //para poder personalizar nuestras excepciones
    public DuplicadoException(String message) {
        super(message);
    }
    
}
