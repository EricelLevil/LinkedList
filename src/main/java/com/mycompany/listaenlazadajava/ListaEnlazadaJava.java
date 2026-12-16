/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.listaenlazadajava;

/**
 *
 * @author PC-Ericel
 */
public class ListaEnlazadaJava {

    public static void main(String[] args) {
        Lista ListaEnlazada1 = new Lista();
        
        ListaEnlazada1.agregarInicio(50);
        ListaEnlazada1.agregarFinal(74);
        ListaEnlazada1.agregarFinal(62);
        ListaEnlazada1.agregarFinal(85);
        ListaEnlazada1.agregarFinal(41);
        
        
        
        ListaEnlazada1.mostrarLista();
        
        ListaEnlazada1.borrarValor(78); //No elimina nada porque no existe dicho nodo en la lista
        ListaEnlazada1.borrarValor(50); //Elimina el valor y pasa a ser cabeza el nodo siguiente (74)
        
        System.out.println("\n");
        ListaEnlazada1.mostrarLista();
    }
}
