/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package src;

/**
 *
 * @author Erdene
 */
import java.util.Scanner;
public class PruebaTdaABB {
    public static void main(String [] args){
        Scanner leer = new Scanner(System.in);
        TdaABB tab = new TdaABB();
        int opc, num;
        do{
            System.out.println("\nMANEJO DE UN ABB DE NUMEROS ENTEROS");
            System.out.println("[1] Insertar");
            System.out.println("[2] Buscar");
            System.out.println("[3] Eliminar");
            System.out.println("[4] Recorrido");
            System.out.println("[5] Finalizar programa");
            System.out.print("�Opcion deseada? [1-5]: ");
            opc = leer.nextInt();
            switch(opc){
                case 1:
                    System.out.println("\nINSERTAR");
                    System.out.print("Ingrese el numero a insertar: ");
                    num = leer.nextInt();
                    try{
                        tab.insertar(num);
                        System.out.print("El numero fue insertado con exito...");
                    } catch(DuplicadoException e){
                        System.out.print(e.getMessage());
                    }
                    leer.nextLine();
                    leer.nextLine();
                    break;
                case 2:
                    System.out.println("\nBUSQUEDA");
                    System.out.print("Ingrese el numero a buscar: ");
                    num = leer.nextInt();
                    Nodo t = tab.buscarNodo(num);
                    if(t != null){
                        System.out.printf("El numero localizado es: %d", t.informacion);
                    }else{
                        System.out.print("El numero no existe en el arbol...");
                    }
                    leer.nextLine();
                    leer.nextLine();
                    break;
                case 3:
                    System.out.println("\nELIMINAR");
                    System.out.print("Ingrese el numero a eliminar ");
                    num = leer.nextInt();
                    try{
                        tab.eliminar(num);
                        System.out.print("El numero fue eliminado con exito...");
                    } catch(NoExisteException e){
                        System.out.print(e.getMessage());
                    }
                    leer.nextLine();
                    leer.nextLine();
                    break;
                case 4:
                    System.out.println("\nRECORRIDO EN ORDEN");
                    tab.recorrerEnOrden();
                    System.out.print("\nFin del recorrido");
                    leer.nextLine();
                    leer.nextLine();
                    break;
                case 5:
                    System.out.println("Fin del programa\nProgramador: Macias Gomez Angel Erdene");
                    break;
                default:
                    System.out.println("Opcion no valida");
                    leer.nextLine();
                    leer.nextLine();
            }
        }while(opc!=5);
    }
}
