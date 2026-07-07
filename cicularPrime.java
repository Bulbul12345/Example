import java.util.Scanner;

public class cicularPrime {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number: ");
        int n=sc.nextInt();
        int count=0;
        int temp=n;
        while(temp!=0)
        {
            temp=temp/10;
            count++;
        }
        //System.out.println(count);
        int mul=1;
        for(int i=1;i<count;i++)
        {
           mul=mul*10;
        }
       // System.out.println(mul);
        int primecount=0;
        for(int i=1;i<=count;i++)
        {
       int d=n/mul;
       int l=n%mul;
       int num=l*10+d;
       boolean isPrime=true;
        for(int k=2;k*k<=n;k++)
        {
         if(n%k==0)
         {
            isPrime=false;
        break;
         }
        }
        if(isPrime)
        {
            primecount++;
        }
        n=num;
        }
        if(primecount==count)
        {
            System.out.println("n is circular prime:");
        }
        else
        {
            System.out.println("not circular: ");
        }
    }
}
