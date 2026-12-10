package model; 

public class Visitante { 
 // atributos //  
    private String nome; 
    private String documento; 
    private String horarioEntrada; 
    private String horarioSaida; 

   public Visitante() {    
       
    }
    // construtor //
    public Visitante (String nome, String documento, String horarioEntrada, String horarioSaida){
        this.nome = nome;
        this.documento = documento;
        this.horarioEntrada = horarioEntrada;
        this.horarioSaida = horarioSaida;
    }

}
    
