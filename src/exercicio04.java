import java.text.DecimalFormat;
import java.util.Random;
import java.util.Scanner;

public class exercicio04 {
    public static void main(String[] args) {

        //carinha de checkpoint//

        //Análise de Vendas de Produtos: Uma loja online vende três categorias de
        //produtos: Eletrônicos, Roupas, e Alimentos. As vendas desses produtos foram
        //registradas ao longo dos últimos 6 meses. Você deve analisar essas vendas
        //para obter insights sobre o desempenho de cada categoria. Instruções:
        //a) Ler os valores fictícios das vendas.
        //b) Calcular o total de vendas por categoria.
        //c) Identificar o mês com o maior número de vendas totais.
        //d) Calcular a média de vendas mensais para cada categoria.

        Random rd = new Random();
        String[] produto = {"Eletrônicos","Roupas","Alimentos"};
        String[] mes = {"Janeiro","Fevereiro","Narço","Abril","Maio","Junho"};
        double[][] venda = new double [produto.length][mes.length];
        DecimalFormat df = new DecimalFormat("#,##0.00");

        double total; //precisa ser zerada toda vez que mudar de categoria
        double maior = 0;
        int index = 0;  //pra descobrir o mes que teve a maior venda

        //soma de produtod, entao eh mais facil calcular por linha

        //Gerando as vendas
        for (int i = 0; i < venda.length; i++) {
            for (int j = 0; j < venda[i].length; j++){
                venda[i][j] = rd.nextDouble(2,6);
                System.out.print(df.format(venda[i][j]) + "\t");
            }
            System.out.println();
        }

        //soma do total de vendas por categoria
        System.out.println();
        System.out.println("Total de vendas por categoria");
        for (int i = 0; i < venda.length; i++){
            total = 0;
            for (int j = 0; j < venda[i].length ;j++){
                total += venda[i][j];
            }
            System.out.println(produto[i] + "-->" + df.format(total));
        }

        //total de vendas por mês
        System.out.println();
        System.out.println("\nTotal de vendas por mês");
        for (int j = 0; j < mes.length; j++) {
            total =0;
            for (int i = 0; i < venda.length; i++){
                total += venda[i][j];
            }
            System.out.print(mes[j] + "-->" + df.format(total));
            if (total > maior) {
                maior = total;
                index = j;
            }
            System.out.println();
        }

        System.out.println();
        System.out.print("Mês com o maior total de vendas: " + mes[index]);






    }
}
