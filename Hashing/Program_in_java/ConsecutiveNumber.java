import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class ConsecutiveNumber {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        Set<Integer>arr=new HashSet<>();
        for(int i=0;i<n;i++){
            arr.add(sc.nextInt());
        }
        int longest=0;
        for(int num:arr){
            if(!arr.contains(num-1)){
                int current=num;
                int length=1;
                while(arr.contains(current+1)){
                    current+=1;
                    length++;
                }
                longest=Integer.max(longest,length);
            }
        }
        System.out.println(longest);
    }
}
