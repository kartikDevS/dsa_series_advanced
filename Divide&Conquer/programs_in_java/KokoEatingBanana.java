import java.util.*;

public class KokoEatingBanana {
    static boolean isPossible(int[] arr,int h,int k){
        int hours=0;
        for(int bananas: arr){
            hours+=(bananas+k-1)/k;
        }
        return hours<=h;
    }

    static int minimumhours(int[] arr,int k){
        int low=1;
        int high=Arrays.stream(arr).max().getAsInt();
        int ans=0;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(isPossible(arr,k,mid)){
                ans=mid;
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return ans;
    }
    
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int k=sc.nextInt();
        System.out.println(minimumhours(arr,k));
        sc.close();
    }
}
