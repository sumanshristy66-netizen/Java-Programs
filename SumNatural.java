import java.util.Scanner;

public class SumNatural{

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int n=sc.nextInt();

        int Sum=0;

        for(int i=1; i<=n; i++){
            Sum=Sum+i;
        }

        System.out.println("Sum of natural numbers="+Sum);
    }
}