import java.util.Scanner;

public class exemplo001 {
    public static void main(String[] args) {

        //numero da linha vem antes do numero da coluna

        Scanner sc = new Scanner(System.in);
        int [] [] m = new int [3] [3];

        //ler os dados
        for (int i = 0; i < m.length; i++) {       //m.lenght so funciona se minha matriz
                                                   // tiver o mesmo numero de coluinas e linhas
            for (int j = 0; j < m.length; j++) {
                System.out.println("Valor: ");
                m[i][j] = sc.nextInt();
            }
        }

        //impressao da matriz
        for (int i = 0; i < m.length; i++){

            for (int j = 0; j < m.length; j++){      //se o numero de linhas for
                System.out.print(m[i][j] + "\t");    // diferente do numero de colunas,
            }                                        //ao em vez de m,.length, eu devo
            System.out.println();                    //colocar no meu segundo for:
                                                     //m[i].length
        }
    }
}
