import java.util.Scanner;

public class EvenOddCount{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter a number:");
        int n= sc.nextInt();

        int even=0;
        int odd=0;

        for(int i=1; i<=n; i++){
            
            if(i%2==0){
                even++;
            }else{
                odd++;
            }
        }
        System.out.println("Count of Even Numbers="+even);
        System.out.println("Count of Odd Numbers="+odd);
    }
}