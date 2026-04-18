import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
        scanner.nextLine();
        System.out.println("Insira o numero de linhas: ");
        int x = scanner.nextInt();
        System.out.println("Insira o numero de colunas: ");
        int y = scanner.nextInt();
        int[][] matrix = new int[x][y];
        scanner.nextLine();
        System.out.println("Insira os elementos da matriz!");

        for (int i = 0; i < matrix.length;i++) {
            for (int j = 0; j < matrix[i].length;j++) {
                matrix[i][j] = scanner.nextInt();
            }
        }

        for (int[] ints : matrix) {
            for (int anInt : ints) {
                System.out.println(anInt);
            }
        }


        System.out.println("Qual numero você deseja ler na matriz?");
        int z = scanner.nextInt();

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (matrix[i][j] == z) {
                    System.out.println("Encontrado na posição [" + i + "][" + j + "]");

                    if (i - 1 >= 0)
                        System.out.println("Número acima: " + matrix[i-1][j]);
                    else
                        System.out.println("Número acima: não existe");

                    if (i + 1 < matrix.length)
                        System.out.println("Número abaixo: " + matrix[i+1][j]);
                    else
                        System.out.println("Número abaixo: não existe");

                    if (j + 1 < matrix[i].length)
                        System.out.println("Número à direita: " + matrix[i][j+1]);
                    else
                        System.out.println("Número à direita: não existe");

                    if (j - 1 >= 0)
                        System.out.println("Número à esquerda: " + matrix[i][j-1]);
                    else
                        System.out.println("Número à esquerda: não existe");
                }
            }
        }
    }
}