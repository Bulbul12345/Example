import java.util.Scanner;

public class Day10 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a: ");
        int a=sc.nextInt();
        //  System.out.println("Enter b: ");
        //  int b=sc.nextInt();
        //  System.out.println("Enter c: ");
        // int c=sc.nextInt();
        // int max=0;
        // if(a>b&&a>c)
        // {
        //     max=a;
        // }
        // else if(b>a&&b>c)
        // {
        //     max=b;
        // }
        // else
        // {
        //     max=c;
        // }
        // System.out.println("maxium value is: "+ max);
        // if(a%4==0&&a%100!=1)
        // {
        //     System.out.println("Leap year: ");
        // }
        int sum=0;
        for(int i=1;i<=a;i++)
        {
            sum=sum+i;
        }
        System.out.println(sum);
    }
}
