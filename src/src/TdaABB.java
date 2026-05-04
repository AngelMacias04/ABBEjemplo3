/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package src;

/**
 *
 * @author Erdene
 */
public class TdaABB {
    private Nodo raiz;
    
    public TdaABB(){
        raiz = null;
    }
    
    public void insertar(int informacion) throws DuplicadoException{
        raiz = insertarRec(raiz, informacion);
    }
    //throws indica que este metodo puede lanzar excepciones
    private Nodo insertarRec(Nodo nodo, int informacion) throws DuplicadoException{
        if(nodo == null){
            return new Nodo(informacion);
        }
        if(informacion < nodo.informacion){
            nodo.izq = insertarRec(nodo.izq, informacion);
        }else{
            if(informacion > nodo.informacion){
                nodo.der = insertarRec(nodo.der, informacion);
            }else{
                throw new DuplicadoException("Ya existe ese numero en el arbol");
            }
        }
        return nodo;
    }
    
    public void eliminar(int informacion) throws NoExisteException{
        raiz = eliminarRec(raiz, informacion);
    }

    private Nodo eliminarRec(Nodo nodo, int informacion) throws NoExisteException{
        if(nodo == null){
            throw new NoExisteException("Ese numero no existe en el arbol");
        }
        if(informacion < nodo.informacion){
            nodo.izq = eliminarRec(nodo.izq, informacion);
        }else{
            if(informacion > nodo.informacion){
                nodo.der = eliminarRec(nodo.der, informacion);
            }else{
                //Nodo con un solo hijo o sin hijo
                if(nodo.izq ==null){
                    return nodo.der;
                }else{
                    if(nodo.der == null){
                        return nodo.izq;
                    }
                }
                //Nodo con dos hijos
                nodo.informacion = minValue(nodo.der);
                nodo.der = eliminarRec(nodo.der, nodo.informacion);
            }
        }
        return nodo;
    }

    private int minValue(Nodo nodo) {
        int min = nodo.informacion;
        while(nodo.izq != null){
            min = nodo.izq.informacion;
            nodo = nodo.izq;
        }
        return min;
    }
    
    public void recorrerEnOrden(){
        recorrerEnOrdenRec(raiz);
    }

    private void recorrerEnOrdenRec(Nodo nodo) {
        if(nodo != null){
            recorrerEnOrdenRec(nodo.izq);
            System.out.print(nodo.informacion + " ");
            recorrerEnOrdenRec(nodo.der);
        }
    }
    
    public Nodo buscarNodo(int informacion){
        return buscarNodoRec(raiz, informacion);
    }
    
    public Nodo buscarNodoRec(Nodo nodo, int informacion){
        if(nodo == null){
            return null;
        }
        if(informacion == nodo.informacion){
            return nodo;
        }
        if(informacion < nodo.informacion){
            return buscarNodoRec(nodo.izq, informacion);
        }else{
            return buscarNodoRec(nodo.der, informacion);
        }
    }
}
