/*
Receba os preços de uma ação nos últimos 10 dias e calcule a média móvel de 3 dias.
Se houver menos de 3 valores no vetor, lance IllegalArgumentException.

Se os preços forem informados incorretamente, capture NumberFormatException.

 */

import java.util.Scanner;

public class Ex02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Insira o tamanho do vetor: ");
        double[] vet = new double[sc.nextInt()];

        // Validação do tamanho
        if (vet.length < 3) {
            throw new IllegalArgumentException("Tamanho insuficiente! Insira um valor acima de 3");
        }

        try {
            // Entrada dos valores
            for (int i = 0; i < vet.length; i++) {
                System.out.println("Insira o valor {" + i + "} do vetor:");
                String entrada = sc.next();  // lê como texto
                vet[i] = Double.parseDouble(entrada); // tenta converter
            }

            // Cálculo da média móvel
            for (int i = 0; i < vet.length - 2; i++) {
                double mediaMovel = (vet[i] + vet[i + 1] + vet[i + 2]) / 3;
                System.out.println("Média Móvel (dia " + (i + 3) + "): " + mediaMovel);
            }

        } catch (NumberFormatException e) {
            System.out.println("Formato inválido de número!");
        }

        sc.close();
    }
}