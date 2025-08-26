/*
Crie um programa para validar uma planilha de riscos (matriz 5x5) com valores entre 0 e 1.
Se a matriz estiver incompleta, trate ArrayIndexOutOfBoundsException.

Se algum valor estiver fora do intervalo [0, 1], exiba mensagem de erro.
 */

public class Ex03 {
    public static void main(String[] args) {

        try {

            double[][] mat = new double[][]{
                    {0.2, 0.5, 0.1, 0.4, 0.3},
                    {0.7, 0.9, 0.3, 0.1, 0.4},
                    {0.1, 0.8, 0.2, 0.8, 0.2},
                    {0.5, 0.4, 0.7, 0.4, 0.1},
                    {0.8, 0.2, 0.9, 0.6, 0.2}
            };

            for (int i = 0; i < 5; i++) {
                for (int j = 0; j < 5; j++) {
                    System.out.print(" " + mat[i][j]);
                    if (mat[i][j] < 0 || mat[i][j] > 1) {
                        System.out.println();
                        throw new IllegalArgumentException("\nErro: Valor inválido encontrado na célula [" + i + "][" + j + "]: " + mat[i][j]);
                    }
                }
                System.out.println();
            }
        }catch (ArrayIndexOutOfBoundsException e){
            System.out.println("\nMatriz incompleta");
        }
    }
}
