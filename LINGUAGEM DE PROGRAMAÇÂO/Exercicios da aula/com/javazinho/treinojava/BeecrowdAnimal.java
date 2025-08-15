package com.javazinho.treinojava;
import java.util.Scanner;
public class BeecrowdAnimal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String primeiro = sc.nextLine();
        String segundo = sc.nextLine();
        String terceiro = sc.nextLine();
        
        if (primeiro.equals("vertebrado")) {
            if (segundo.equals("ave")) {
                if (terceiro.equals("carnivoro")) {
                    System.out.println("aguia");
                } else if (terceiro.equals("onivoro")) {
                    System.out.println("pomba");
                }
            } else if (segundo.equals("mamifero")) {
                if (terceiro.equals("onivoro")) {
                    System.out.println("homem");
                } else if (terceiro.equals("herbivoro")) {
                    System.out.println("vaca");
                }
            }
        } else if (primeiro.equals("invertebrado")) {
            if (segundo.equals("inseto")) {
                if (terceiro.equals("hematofago")) {
                    System.out.println("pulga");
                } else if (terceiro.equals("herbivoro")) {
                    System.out.println("lagarta");
                }
            } else if (segundo.equals("anelideo")) {
                if (terceiro.equals("hematofago")) {
                    System.out.println("sanguessuga");
                } else if (terceiro.equals("onivoro")) {
                    System.out.println("minhoca");
                }
            }
        }
        
    }
}
