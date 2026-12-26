import java.util.*;

public class SortBySetBits {

    static int countbits(int x){
        int count=0;
        while(x!=0){
            count+=(x&1);
            x>>>=1;
        }
        return count;
    }
    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number of elements: ");
        int n=sc.nextInt();
        Integer[] arr=new Integer[n];
        for(int i=0;i<n;i++){
            System.out.print("Enter "+ i +" element: ");
            arr[i]=sc.nextInt();
        }
        Arrays.sort(arr,(a,b)->Integer.compare(countbits(b),countbits(a)));
        sc.close();
        System.out.print("Elements after sort are: ");
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }  
    }
}
