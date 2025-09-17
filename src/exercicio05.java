import java.util.Random;
import java.util.Scanner;

public class exercicio05 {
    public static void main(String[] args) {

        //Faça um programa em Java que leia uma matriz C2x3. Gere e imprima a matriz
        //transposta Ct
        //. A matriz transposta é gerada trocando os elementos da linha pela
        //coluna. Veja o exemplo a seguir

        Scanner sc = new Scanner(System.in);
        int totalLinha, totalColuna;
        Random rd = new Random();

        System.out.println("Total de linhas: ");
        totalLinha = sc.nextInt();

        System.out.println("Total de colunas: ");
        totalColuna = sc.nextInt();


        //a linha vira a coluna e a coluna vira a linha
        int[][] m = new int [totalLinha][totalColuna];
        int[][] mt = new int [totalColuna][totalLinha];


        //gerar e imprimir a matriz m
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                m[i][j] = rd.nextInt(15);
                mt[j][i] = m[i][j];
                System.out.print(m[i][j] + "\t");
            }
            System.out.println();
        }


        //impressao da matriz transposta
        System.out.println();
        for (int i = 0; i < mt.length; i++) {
            for (int j = 0; j < mt[i].length; j++){
                System.out.print(mt[i][j] + "\t");
            }
            System.out.println();
        }

    }
}
