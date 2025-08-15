/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package InterfacePI;

/**
 *
 * @author Pedro
 */
public class Corretor {
    private String nome, cresci, telefone_comercial, email, especialidade;
    
     public String getNome() {
        return nome;
    }
     public void setNome(String nome) {
         this.nome = nome;
     }
     
     public String getCresci() {
         return cresci;
     }
   
    public void setCresci(String cresci) {
        this.cresci = cresci;
    }
    
     public String getTelefone_comercial() {
         return telefone_comercial;
     }
     
     public void setTelefone_comercial(String telefone_comercial) {
         this.telefone_comercial = telefone_comercial;
        
     }
     
     public String getEmail() {
         return email;
     }
     
     public void setEmail(String email) {
         this.email = email;
     }
     
     public String getEspecialidade() {
         return especialidade;
     }
     
     public void setEspecialidade(String especialidade){
         this.especialidade = especialidade;
     }
     
      public String status() {
        return  """
                ----Dados do cadastro:----
                nome: """ + this.nome + 
                "\nCresci: " + this.cresci + 
                "\nTelefone: " + this.telefone_comercial +
                "\nEmail: " + this.email +
                "\nEspecialidade: " + this.especialidade;
               
                
        
    }

   
}
