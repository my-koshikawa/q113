
import java.util.Scanner;
    class q113{
        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);

            String line = sc.nextLine();
            String[] tmp = line.split(" ");
            int n = Integer.parseInt(tmp[0]);//n種類
            int m = Integer.parseInt(tmp[1]);//m人の客

            String lineA = sc.nextLine();//商品の値段配列
            String[] products = lineA.split(" ");
            int[] prodP = new int[n];
            for (int j = 0; j < n; j++){
                prodP[j] = Integer.parseInt(products[j]);
            }

            String lineB = sc.nextLine();//客の予算配列
            String[] budget = lineB.split(" ");
            int[] BUDGET = new int[m];
            for (int i = 0; i < m; i++){
                BUDGET[i] = Integer.parseInt(budget[i]);
            }

            int temporary = 0; //一人の客の暫定購入金額
            int total = 0;//総売り上げ

            for (int i = 0; i < m; i++){//iは客番号
                for (int j = 0; j < n; j++){//jは商品番号
                    if (BUDGET[i] >= prodP[j]){
                        if (prodP[j] > temporary){
                            temporary = prodP[j];
                        }
                    }    
                }
                total += temporary;
                temporary = 0;
            }
            System.out.println(total);
        }
    }