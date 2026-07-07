import java.util.Scanner;

public class Day12 {
public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter n: ");
    int n=sc.nextInt();
    // int p=1;
    // for(int i=1;i<=n;i++)
    // {
    //     p=p*i;
    // }
    // System.out.println(p);
    // int pre=0;
    // int curr=1;
    // for(int i=1;i<=n;i++)
    // {
    //     System.out.print(pre +" ");
    //     int next=pre+curr;
    //     pre=curr;
    //     curr=next;
    // }

    // for(int i=1;i<=n;i++)
    // {
    //     if(n%i==0)
    //         System.out.print(i +" ");
    // }
    // int sum=0;
    // int r=0;
    // int temp=n;
    // while(temp!=0)
    // {
    //    r=temp%10;
    //    sum=sum+r*r*r;
    //    temp=temp/10;
    // }
    // if(n==sum)
    //     System.out.println("No is Armstrong: ");
    // else
    //     System.out.println("Not");

    int r=0;
    while(n!=0)
    {
         r=n%10;
        switch (r) {
            case 1:System.out.print("one ");
                 break;
                 case 2:System.out.print("two ");
                 break;
                 case 3:System.out.print("three ");
                 break;
                 case 4:System.out.print("four ");
                 break;
                 case 5:System.out.print("five ");
                 break;
                 case 6:System.out.print("six ");
                 break;
                 case 7:System.out.print("seven ");
                 break;
                 case 8:System.out.print("eight ");
                 break;
                 case 9:System.out.print("nime ");
                 break;
        case 10:System.out.print("ten ");
                 break;
            default:System.out.print("Invalid number");
                break;
        }
        n=n/10;
    }
}
    
} 
