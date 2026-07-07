import java.util.Scanner;

public class Task{
    public static void main(String[] args) {
        // Scanner sc= new Scanner (System.in);
        // System.out.println("Enter n: ");
        // int n=sc.nextInt();
        // for(int i=1;i<=30;i++)
        // {

        //     //System.out.print(i +" ");
        //     // if(i%2==0)
        //     // {
        //     //     System.out.print(i+" ");
        //     // }
        //     if(i%3==0)
        //         System.out.print(i+" ");
        // }
        // int prev=0;
        // int curr=1;
        // for(int i=1;i<=n;i++)
        // {
        //     System.out.print(prev +" ");
        //     int next=prev+curr;
        //     prev=curr;
        //     curr=next;
        // }

        // Brute force to find gcd and lcm
        // int x=18;
        // int y=12;
         //int gcd=1;
        // for(int i=1;i<=Math.min(x,y);i++)
        // {
        //     if(x%i==0&&y%i==0)
        //     {
        //         gcd=i;
        //     }
            
        // }
        // int lcm=(x*y)/gcd;
        // System.out.print(gcd +" " +  lcm);
        //System.out.println(Math.min(x, y));


        //Optimized approch to find gcd and lcm
    //     int orignalx=x;
    //     int orignaly=y;
    //     while(y!=0)
    //     {
    //         int r=x%y;
    //       x=y;
    //       y=r;  
    //     }
    //    int gcd=x;
    //    System.out.println(gcd);
    //    int lcm=(orignalx*orignaly)/gcd;
    //    System.out.println(lcm);

      
    //   for(int i=10;i<=20;i++)
    //   {
    //     boolean isPrime=true;
    //   for(int j=2;j<=Math.sqrt(i);j++)
    //   {
    //     if(i%j==0)
    //     {
    //         isPrime=false;
    //         break;
    //     }
    //   }
    //   if(isPrime)
    //     System.out.print(i+" ");

//covert decimal to binary
        //  int x=257;
        //  int binary[]=new int[32];
        //  int i=0;
        //  while(x!=0)
        //  {
        //     binary[i]=x%2;
        // i++;
        //     x=x/2;
             
        //  }
        //  for(int j=i-1;j>=0;j--)
        //  {
        //     System.out.print(binary[j]+" ");
        //  }


// convert binary to decimal
        // int x=111111;
        // double sum=0;
        // int count=0;
        // while(x!=0)
        // {
        //     int d=x%10;
        //     sum=sum+d*Math.pow(2, count);
                
        //     x=x/10;
        //     count++;
            
        // }
        // System.out.println(sum);

    //     int n=28;
    //     int sum=0;
    //     for(int i=1;i<6;i++)
    //     {
    //         if(n%i==0)
    //         {
    //            sum=sum+i;
    //         }
    //     }
    //    // System.out.println(sum);
    //    if(n==sum)
    //    {
    //     System.out.println("no is perfect number");
    //    }
    //    else
    //     System.out.println("Not perfect number:");

    int x=75;
    for(int i=2;i<=Math.sqrt(x);i++)
    {
        while(x%i==0)
        {
            x=x/i;
           // System.out.print(i+" ");
        }  
    }
     if(x>1)
        System.out.println(x);
    }
}
