import java.util.Scanner;

public class MissingNumber {
    public static void main(String[] args) {
        System.out.println("Enter string: ");
        Scanner sc=new Scanner(System.in);
        String input=sc.next();
        String[] tokens=input.split(",");
        int sum=0;
        int largest=Integer.MIN_VALUE;
        for(String token: tokens){
            int a=Integer.parseInt(token.trim());
            sum+=a;
            if(a>largest)largest=a;
        }
        long total=(long)largest*(largest+1)/2;
        int missing=(int)total-sum;
        System.out.println("Missing number is: "+missing);
        sc.close();
    }
}
