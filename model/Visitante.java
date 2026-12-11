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
    // getter e setters //
      public String getNome (){
        return this.nome;
    }
    public void setNome (String nome){
        this.nome = nome;
    }
   
    public String getDocumento (){
        return this.documento;
    }

     public void setDocumento (String documento){
        this.documento = documento;
    }
   
     public String getHorarioEntrada (){
        return this.horarioEntrada;
    }
    public void setHorarioEntrada (String documento){
        this.documento = documento;    
    }
      public String getHorarioSaida (){
        return this.horarioSaida;
    }
    public void setHorarioSaida (String horarioSaida){
        this.horarioSaida = horarioSaida;
    }

}
    
