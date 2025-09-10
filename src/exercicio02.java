import java.util.Random;

public class exercicio02 {
    public static void main(String[] args) {

        //Escreva um programa em Java que preencha uma matriz D10x10 com valores
        //aleatórios entre 0 e 1000. Imprima o maior valor armazenado bem como a sua
        //localização (linha e coluna). Observação: caso o maior valor se repetida dentro da
        //matriz, todas as localizações deverão ser impressas.


        Random rd = new Random();
        int [] [] m = new int [5] [5];
        int maior = Integer.MIN_VALUE;
        int totalRepeticao = 0;

        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m.length; j++) {
                m[i][j] = rd.nextInt(0,11);

                //impressao da matriz
                System.out.print(m[i][j] + "\t");

                if (m[i][j] > maior) {
                    maior = m[i][j];

                }
            }
            System.out.println();
        }

        System.out.println("Maior valor: " + maior);

        //Imprimi a localizacao do maior valor
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m.length; j++) {
                if (m[i][j] == maior) {
                    System.out.println("(" + i + ", " + j + ")");
                }
            }
        }









    }
}
