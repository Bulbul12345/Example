import java.util.Scanner;

public class Day15 {
 public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter n: ");
    int n=sc.nextInt();
//     System.out.println("Enter two number: ");
//     int start=sc.nextInt();
//     int end=sc.nextInt();
//     boolean isPrime=true;
//     // if(n==0||n==1)
//     //     isPrime=false;
//     for(int j=start;j<=end;j++)
//     {
//     for(int i=2;i<n;i++)
//     {
//         if(n%i==0)
//             isPrime=false;
//     }
//     if(isPrime)
//         System.out.println("No is prime: "+ j);
//     else
//         System.out.println("not: ");
// }
// int r=0;
// int rev=0;
// int temp=n;
// while(temp!=0)
// {
//      r=temp%10;
//     rev=rev*10+r;
//     temp=temp/10;
// }
// System.out.println(rev);
// if(n==rev)
// System.out.println("No is pallindrom: ");
// else
//     System.out.println("Not: ");
for(int i=1;i<=n;i++)
{
    for(int j=1;j<n+1-i;j++)
    {
        System.out.print(" ");
    }
    for(int j=1;j<=2*i-1;j++)
    {
        System.out.print("*");
    }
    System.out.println();
}
// for(int i=n;i>=1;i--)
// {
//     for(int j=1;j<=i;j++)
//     {
//         System.out.print("*");
//     }
//     System.out.println();
// }
 }   
}
