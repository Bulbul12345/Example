import java.util.Scanner;

public class Prime {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter value of temp: ");
        int n=sc.nextInt();
        // boolean isPrime=true;
        // for(int i=2;i*i<=temp;i++)
        // {
        //     if(temp%i==0)
        //     {
        //         isPrime=false;
        //         break;
        //     }
        // }
       
        // System.out.println("Enter num2: ");
        // int num2=sc.nextInt();
      //  boolean isPrime1=true;
        // for(int i=2;i*i<=num2;i++)
        // {
        //     if(num2%i==0)
        //     {
        //         isPrime1=false;
        //         break;
        //     }
        // }

      // System.out.println(temp-num2);
    //   if(isPrime&&isPrime1&&temp-num2==2)
    //   {
    //     System.out.println("Twin prime: ");
    //   }
    //    else
    //    {
    //     System.out.println("not twin prime: ");
    //    }
    // boolean iscoPrime=true;
    // for(int i=2; i<=Math.min(temp, num2); i++)
    // {
    //     if(temp%i==0 && num2%i==0)
    //     {
    //         iscoPrime=false;
    //         break;
    //     }
    // }
    // if(iscoPrime)
    //     System.out.println("Numbers are coprime: ");
    // else
    //     System.out.println("Numbers are not coprime: ");
    
    // int maxfactor=1;
    // for(int i=2;i<=temp;i++)
    // {
    //       boolean isPrimefactor=true;
    //     if(temp%i==0)
    //     {
          
    //         for (int j = 2; j*j < i; j++) {
    //            if(i%j==0)
    //             {
    //                  isPrimefactor=false;
    //                  break;
    //             } 
                
    //         }
    //         if(isPrimefactor)
    //         {
    //             maxfactor=i;
    //         }
    //                // System.out.print(i+" ");
    //     }
        
    // }
    // System.out.print(maxfactor+" ");
    // boolean isPrime=true;
    // for(int i=2;i*i<=temp;i++)
    // {
    //     if(temp%i==0)
    //     {
    //         isPrime=false;
    //         break;
    //     }

    // }
    // // if(isPrime)
    // //     System.out.println("No is prime");
    // // else
    // //     System.out.println("Not prime: ");

    // int rev=0;
    // int temp=temp;
    // while (temp!=0) {
    //     int d=temp%10;
    //     rev=rev*10+d;
    //     temp=temp/10;
         
    // }
    // System.out.println(rev);
    // boolean revPrime=true;
    //  for(int i=2;i*i<=rev;i++)
    // {
    //     if(rev%i==0)
    //     {
    //         revPrime=false;
    //         break;
    //     }

    // }
    // // if(revPrime)
    // //     System.out.println("No is prime");
    // // else
    // //     System.out.println("Not prime: ");
    // if(isPrime&&revPrime)
    //     System.out.println("empirer no: ");
    // else
    //     System.out.println("not emprire no");

//       int currenno=temp+1;
//     //System.out.println(currenno);
//      while (true) {
//          boolean isnextPrime=true;
//         for(int i=2;i<currenno;i++)
//         {
//              if(currenno%i==0)
//              {
//                 isnextPrime=false;
//                 break;
//              }
//      }
//  if(isnextPrime)
//               {
//            // System.out.println(currenno);
//           break;
//               }
//               currenno++;
//     }
// int nextdist=currenno-temp;
// //System.out.println(nextdist);

// int n=temp-1;
// while(true)
// {
//     boolean isprevprime=true;
//     for(int i=2;i<n;i++)
//     {
//         if(n%i==0)
//         {
//             isprevprime=false;
//             break;
//         }
//     }
//     if(isprevprime)
//     {
//         //System.out.println(n);
//         break;
//     }
//     n--;
// }
// int prevdist=temp-n;
// //System.out.println(prevdist);
 
// if(nextdist<prevdist)
// {
//     System.out.println("colesest prime no is: "+currenno);
// }
// else
// {
//     System.out.println("coleset prime no is : "+n);
// }


int temp=n;
int count=0;
while(temp!=0)
{
    temp=temp/10;
    count++;
}
System.out.println(count);
int muti=1;
for(int i=1;i<count;i++)
{
    muti=muti*10;
}
System.out.println(muti);
int cirunumber=0;
for(int i=1;i<=count;i++)
{
    
while(n!=3)
{
    int d=n%muti;
    System.out.println(d);
    n=n/muti;
     cirunumber=cirunumber*10+d;
}
System.out.println(cirunumber);
n=cirunumber;
       }
    }   
    }
