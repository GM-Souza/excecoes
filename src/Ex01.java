/*
1. Controle de Saldo de Contas
Crie um programa que armazene os saldos de 10 contas bancárias em um vetor.
 O usuário deve poder buscar o saldo de uma conta pelo índice do vetor.
Se o usuário inserir um índice inválido, capture e trate ArrayIndexOutOfBoundsException.

 */

import java.util.Scanner;

public class Ex01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[]vet = new double[]{100, 200, 300, 400, 500, 600, 700, 800, 900, 1000};

        try {
            System.out.println("Insira um indice entre 0 e 9: ");
            int escolheIndice = sc.nextInt();
            System.out.println(vet[escolheIndice]);
        }catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Erro: Conta não encontrada!");
        }



        sc.close();
    }
}