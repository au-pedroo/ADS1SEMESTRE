package com.javazinho.treinojava;
import java.util.Scanner;
public class BeecrowdJogo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int horainicial = sc.nextInt();
        int minutoinicial = sc.nextInt();
        int horafinal = sc.nextInt();
        int minutofinal = sc.nextInt();
        
        // Converte tudo para minutos
        int inicioEmMinutos = horainicial * 60 + minutoinicial;
        int fimEmMinutos = horafinal * 60 + minutofinal;

        // Se terminou antes de começar, significa que passou da meia-noite
        if (fimEmMinutos <= inicioEmMinutos) {
            fimEmMinutos += 24 * 60;
        }

        int duracao = fimEmMinutos - inicioEmMinutos;
        int horas = duracao / 60;
        int minutos = duracao % 60;

        System.out.printf("O JOGO DUROU %d HORA(S) E %d MINUTO(S)%n", horas, minutos);

       
    }
}
