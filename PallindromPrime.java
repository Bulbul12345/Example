public class PallindromPrime {
    public  static int pallindrom(int n)
    {
       int temp=n;
        int rev=0;
        while (temp!=0) {
            int d=temp%10;
          rev=rev*10+d;
          temp=temp/10;
        }
        return rev;
    }
    public static void main(String[] args) {
        int n=123;
        int num=PallindromPrime.pallindrom(n);
        System.out.println(num);
       
    }
    
    }

