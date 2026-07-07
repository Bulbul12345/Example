import java.util.Scanner;

public class Day1 {
    public static void main(String[] args) {
        // Scanner sc=new Scanner(System.in);
        // System.out.println("Enter a number: ");
        // int n1= sc.nextInt();
        // System.out.println("Enter o operator: ");
        // char opr=sc.next().charAt(0);
        // int n2=sc.nextInt();
        // System.out.println(n1+n2);
        int x=0;
         int low=0;
        int high=x-1;
        int ans=0;
        while(low<=high)
        {
            int mid=low+(high-low)/2;
            if(mid*mid==x)
            {

                System.out.println(mid);
                break;
            }

            if(mid*mid<=x)
            {
                ans=mid;
                low=mid+1;
                 
                
            }
            else
            {
                high=mid-1;
            }
        }
        System.out.println(low);
        
    }
}
