package com.javazinho.treinojava;
import java.util.Scanner;
public class BeeCrowdMédia3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double n1, n2, n3, n4, media, exame, mediafinal;
        n1 = sc.nextDouble();
        n2 = sc.nextDouble();
        n3 = sc.nextDouble();
        n4 = sc.nextDouble();
        media = (n1*2 + n2*3 + n3*4 + n4*1)/10;
        System.out.append("Média: "+media);
        
        if(media >=7){
            System.out.println("Aluno aprovado.");
        }else if(media <5){
            System.out.println("Aluno reprovado.");
        }else{
            System.out.println("Aluno em exame.");
            exame = sc.nextDouble();
            System.out.println("Nota do exame: "+exame);
        }
    }
}
