/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package InterfacePI;

/**
 *
 * @author Pedro
 */
public class Cadastro {
      
       
    
    private String nome, cpf, telefone, email;
    
     public String getNome() {
        return nome;
    }
     public void setNome(String nome) {
         this.nome = nome;
     }
     
     public String getCpf() {
         return cpf;
     }
     
     public void setCpf(String cpf) {
         this.cpf = cpf;
     }
    
     public String getTelefone() {
         return telefone;
     }
     
     public void setTelefone(String telefone) {
         this.telefone = telefone;
        
     }
     
     public String getEmail() {
         return email;
     }
     
     public void setEmail(String email) {
         this.email = email;
     }
     
      public String status() {
        return  """
                ----Dados do cadastro:----
                nome: """ + this.nome + 
                "\nCpf: " + this.cpf + 
                "\nTelefone: " + this.telefone +
                "\nEmail: " + this.email ;
               
                
        
    }

 
     
}
