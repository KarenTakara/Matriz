import java.text.DecimalFormat;
import java.util.Random;

public class exercicio03 {
    public static void main(String[] args) {

        //CHECKPOINT --- achar a media por mes, ou seja por coluna

        //Análise de Temperaturas Médias Anuais: Você foi contratado para realizar a
        //análise das temperaturas médias anuais de uma cidade ao longo dos últimos 10
        //anos. Os dados são fornecidos em um formato de matriz (array bidimensional),
        //onde cada linha representa um ano e cada coluna representa um mês (de janeiro a
        //dezembro). Instruções:
        //a) Crie uma matriz de 10x12 contendo as temperaturas médias mensais de cada
        //ano (valores fictícios podem ser utilizados para testar o código).
        //b) Calcule a média de cada linha (ano).
        //c) Determine o ano com a maior média e o ano com a menor média.


        Random rd = new Random();
        double [] [] temperatura = new double [3][12];
        DecimalFormat df = new DecimalFormat("0.00°");
        double[] media = new double[temperatura.length];
        double aux;
        double maiorMedia = Double.MIN_VALUE;
        double menorMedia = Double.MAX_VALUE;
        int anoMaior = 0;
        int anoMenor = 0;


        //gerando, armazeNANDO E IMPRIMINDO OS DADOS
        for (int i = 0; i < temperatura.length; i++) {
            aux = 0;

            for (int j = 0; j < temperatura[i].length; j++) {
                temperatura[i][j] = rd.nextDouble(0,11);
                System.out.print(df.format(temperatura[i][j]) + "\t");

                aux += temperatura[i][j];
            }

            System.out.println();
            media[i] = aux / temperatura[i].length;

            if (media[i] > maiorMedia) {
                maiorMedia = media[i];
                anoMaior = i;
            }

            if (media[i] < menorMedia) {
                menorMedia = media[i];
                anoMenor = i;
            }
        }

        //Impressao da media de cada ano
        System.out.println();

        for (int i = 0; i < media.length; i++) {
            System.out.println("Ano " + (i+1) + "--> " + df.format(media[i]));
        }

        //Impressao do ano com a maior e menor media
        System.out.println("Ano com maior media de temperatura: " +anoMaior);
        System.out.println("Ano com menor media de temperatura: " +anoMenor);

        //o primeiro ano comeca com 0, entao nao se preocupe com a impressao se sair o na media



    }
}
