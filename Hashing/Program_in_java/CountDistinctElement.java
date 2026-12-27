import java.util.HashMap;
import java.util.Scanner;

public class CountDistinctElement {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int k=sc.nextInt();
        HashMap<Integer,Integer>freq=new HashMap<>();
        for(int i=0;i<k;i++){
            freq.put(arr[i],freq.getOrDefault(arr[i],0)+1);
        }
        System.out.println(freq.size());
        for(int i=k;i<n;i++){
            int outgoing=arr[i-k];
            int updated=freq.get(outgoing)-1;
            if(updated==0){
                freq.remove(outgoing);
            }
            else{
                freq.put(outgoing,updated);
            }
            freq.put(arr[i],freq.getOrDefault(arr[i], 0)+1);
            System.out.println(freq.size());
        }
        sc.close();
    }
}
