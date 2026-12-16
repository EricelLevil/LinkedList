/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.listaenlazadajava;

/**
 *
 * @author PC-Ericel
 */
public class Lista {
    Nodo cabeza;   
    /*Si no se tiene cabeza (o raiz) no se podra tener acceso a nunguno de 
    los elementos de la lista enlazada*/
    
    
    public void agregarFinal(int valor){
         //Verificacion de si la lista está vacia, ya que si está vacia el primero se volverá la cabeza
         if(vacia() == true){
             cabeza = new Nodo(valor); //Creamos la cabeza de la lista en caso de que no exista
             return;
         }
         
         //Repetir hasta llegar al ultimo elemento para pdoer agregarlo
         Nodo auxiliar = cabeza;
         while(auxiliar.siguiente != null){
             auxiliar = auxiliar.siguiente;
         }
         
         auxiliar.siguiente = new Nodo(valor); //Creacion del ultimo elemento de la lista si ya existe cabeza en la lista
   }
    
    public void agregarInicio(int valor){
        if(vacia() == true){    //Siempre verificar que al inicio no haya nodos porque sio no hay ese se agregará para cabeza
            cabeza = new Nodo(valor);
            return;
        }
        
        
        //Añadir nodo al inicio de la lista 
        Nodo auxiliar = cabeza;
        cabeza = new Nodo(valor);
        cabeza.siguiente = auxiliar;
    }
    
    public void borrarValor(int valor){
        if(vacia() == true){
            System.out.println("No hay elementos en la lista");
            return;
        }
        //Solo si la cabeza es el nodo que queremos eliminar, el nodo siguiente de la cabeza pasa a ser la nueva cabeza de la lista
        if(cabeza.valor == valor){
            cabeza = cabeza.siguiente;
            return;
        }
        //Iterar iniciando de la cabeza verificando si es igual el valor al nodo que queremos eliminar
        Nodo auxiliar = cabeza; //Nodo que recorrera la lista enlazada hasta encontrar el nodo
        while(auxiliar.siguiente != null){
            if(auxiliar.siguiente.valor == valor){
                 auxiliar.siguiente = auxiliar.siguiente.siguiente;
                 return;
            }
            auxiliar = auxiliar.siguiente;
        }
    }
    
    public void mostrarLista(){
        if(vacia()){
            System.out.println("Lista vacia");
            return;
        }
        
        //Si la lista no está vacia
        System.out.println("Lista enlazada completa:");
        Nodo auxiliar = cabeza;
        while(auxiliar != null){
            System.out.print(auxiliar.valor + "\t");
            auxiliar = auxiliar.siguiente;
        }
        
    }
    
    
    private boolean vacia(){
        if(cabeza == null){
            return true;
        }else{
            return false;
        }
      
    }
    
}
