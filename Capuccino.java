/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ufu.ppp.ppplab6;

/**
 *
 * @author fabiola
 */
public class Capuccino extends Bebida {
    @Override
    public void preparaBebida() {
        // preparando cafe
        System.out.println("preparando o capuccino");
    }

    @Override
    public void adicionaCondimentos() {
        System.out.println("adicionando condimentos no capuccino");
    }
}
