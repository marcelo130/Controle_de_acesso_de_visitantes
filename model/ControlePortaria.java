package model;

public class ControlePortaria {
    //atributos//
    private String visitantes;
    private int quantidadeVisitantes;


    // Construtor//
    public ControlePortaria() {
        Visitantes visitantes = new Visitante[5];
        quantidadeVisitantes = 0;
    }
    //contrutor vazio//
    public ControlePortaria() {
       

    }
    
    //getter e setters//
    public String getQuantidadeVisitantes (){
        return this.quantidadeVisitantes;
    }
    public void setQuantidade (String quantidadeVisitantes){
        this.quantidadeVisitantes = quantidadeVisitantes;
    }
     public String getVisitantes (){
        return this.visitantes;
    }
    public void setVisitantes (String visitantes){
        this.visitantes = visitantes;
    }
}
