import java.util.Scanner;

public class matrizAtividade {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o primeiro número inteiro: ");
        int n1 = sc.nextInt();

        System.out.println("digite o segundo número inteiro: ");
        int n2 = sc.nextInt();

        int[][] mat = new int[n1][n2];

        for (int i=0; i< n1; i++) {
            for (int j=0; j< n2; j++) {
                mat[i][j] = sc.nextInt();
            }
        }

        for (int i = 0; i < n1; i++) {
            for (int j = 0; j < n2; j++) {
                System.out.print(mat[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println("qual posição na matriz você deseja? Digite um número presente na matriz ");
        int posicao = sc.nextInt();

        for(int i = 0; i < n1; i++) {
            for (int j = 0; j < n2; j++) {
                if(mat[i][j] == posicao){
                    System.out.println("Position " + i + "," + j + ":");

                    if (j > 0) {
                        System.out.println("Left: " + mat[i][j-1]);// Se 'j' for maior que 0, printa quem está à esquerda.
                        // O programa mantém a linha 'i' (não mexe) e busca a coluna 'j-1'.
                        // Como 'j' é maior que 0, a matemática garante que existe uma coluna anterior a ele.
                    }
                    if (i > 0) {
                        System.out.println("Up: " + mat[i-1][j]); // Se 'i' for maior que 0, printa quem está em cima.
                        // O programa mantém a coluna 'j' (não mexe) e busca a linha 'i-1'.
                        // Como 'i' é maior que 0, a matemática garante que existe uma linha anterior (acima) dele.
                    }
                    if (j < mat[i].length-1) {
                        System.out.println("Right: " + mat[i][j+1]);// 'mat[i].length - 1' representa a última coluna da matriz.
                        // Se 'j' for menor que o limite final, printa quem está à direita.
                        // O programa mantém a linha 'i' (não mexe) e busca a coluna seguinte 'j+1'.
                        // Como ele ainda não chegou no fim, a matemática garante que existe um próximo número.

                    }
                    if (i < mat.length-1) {
                        System.out.println("Down: " + mat[i+1][j]);// 'mat.length - 1' representa a última linha da matriz.
                        // Se 'i' for menor que o limite final, printa quem está embaixo.
                        // O programa mantém a coluna 'j' (não mexe) e busca a linha seguinte 'i+1'.
                        // Como ele ainda não bateu no fundo, a matemática garante que existe uma linha abaixo dele.
                    }

                    //OBS.: EU FIZ O CÓDIGO, SÓ PEDI QUE A IA ME EXPLICASSE MELHOR OS PASSOS
                }
            }
        }

        sc.close();
    }
}