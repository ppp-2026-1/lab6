package br.ufu.ppp.ppplab6;

public abstract class Bebida {
    
    public void aqueceAgua(){
        // aquecendo agua
        System.out.println("Aquecendo agua");
    }
    
    public void colocaNaXicara(){
        // colocando na xicara
        System.out.println("Colocando na xicara");
    }
    
    public abstract void preparaBebida();
    
    public abstract void adicionaCondimentos();
    
    public void fazBebida(){
        aqueceAgua();
        preparaBebida();
        colocaNaXicara();
        adicionaCondimentos();
    }
    
}




