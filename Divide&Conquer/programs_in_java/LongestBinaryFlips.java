import java.util.Scanner;

public class LongestBinaryFlips {
    static int longestBinary(int[] arr,int k){
        int left=0;
        int right=0;
        int maxLen=0;
        int zeroCount=0;
        while(right<arr.length){
            if(arr[right]==0)zeroCount++;
            while(zeroCount>k){
                if(arr[left]==0)zeroCount--;
                left++;
            }
            maxLen=Integer.max(maxLen,right-left+1);
            right++;
        }
        return maxLen;
    }
    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number of elements: ");
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.print("Enter number of flips allowed: ");
        int k=sc.nextInt();
        System.out.println("Longest Binary is of length: "+longestBinary(arr,k));
        sc.close();
    }
}
