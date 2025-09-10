import java.util.Scanner;

public class exercicio01 {
    public static void main(String[] args) {

        //Escreva um programa em Java que preencha uma matriz quadrada de ordem 4 com
        //valores inteiros aleatórios. Em seguida:

        //a) Mostre a soma dos elementos da diagonal principal.
        //b) Mostre a soma dos elementos da diagonal secundária.


        Scanner sc = new Scanner(System.in);
        int [] [] m = new int [4] [4];
        int dp = 0, ds = 0;

        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m.length; j++) {
                System.out.println("Insira um valor: ");
                m[i][j] = sc.nextInt();
            }
        }

        //impressao da matriz
        for (int i = 0; i < m.length; i++){

            for (int j = 0; j < m.length; j++){
                System.out.print(m[i][j] + "\t");
            }
            System.out.println();
        }


        //a) Mostre a soma dos elementos da diagonal principal
        for (int i = 0; i < m.length; i++){

            for (int j = 0; j < m.length; j++){

                //verificar se estou na diagonal principal      //consigo colocar isso no for da impressao da matriz pra fazer tudo de uma vez so
                if (i == j) {
                    dp += m[i][j];
                }

                //b) Mostre a soma dos elementos da diagonal secundária.
                if ( i + j == m.length-1){
                    ds += m[i][j];
                }

            }
            System.out.println();
        }

        System.out.println("\n Diagonal principal: " + dp);

        System.out.println("\n Diagonal secundaria: " + dp);
    }
}
