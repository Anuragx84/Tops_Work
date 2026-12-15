/*3.
Write a Java program that takes an array of 10 transaction amounts (double) representing recent Zomato orders and 
calculates the total spent, the minimum, and the maximum order value.
*/
import java.util.Scanner;

class Task3{
    public static void main(String[] args){
        double total = 0,min,max;
        Scanner sc = new Scanner(System.in);
        double transactions[] = new double[10];
        for(int i=0;i<transactions.length;i++){
            transactions[i] = sc.nextDouble();
        }

        max = min = transactions[0];
        for(int i=0;i<transactions.length;i++){
            total += transactions[i];
            if(min>transactions[i]){
                min = transactions[i];
            }
            if(max<transactions[i]){
                max = transactions[i];
            }
        }
        sc.close();
        System.out.println("Total amount = " + total + "    Minimum order = " + min + "  Maximum order = " + max);
    }
}