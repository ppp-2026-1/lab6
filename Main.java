/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ufu.ppp.ppplab6;

/**
 *
 * @author fabiola
 */
public class Main {
    
    public static void main(String ... args){
        Bebida meuCafeh = new Cafe();
        meuCafeh.fazBebida();
        
        Bebida chaDeCamomila = new Cha();
        chaDeCamomila.fazBebida();
    }
    
}
