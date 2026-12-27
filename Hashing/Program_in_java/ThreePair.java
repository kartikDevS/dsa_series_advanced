import java.util.*;

public class ThreePair {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int m=sc.nextInt();
        HashMap<Integer,Integer>arr=new HashMap<>();
        for(int i=0;i<n;i++){
            int val=sc.nextInt();
            if(val<=m){
                arr.put(val,arr.getOrDefault(val, 0)+1);
            }
        }
        int triplets=0;
        for(Map.Entry<Integer,Integer>entry: arr.entrySet()){
            int count=entry.getValue()/3;
            triplets+=count;
            entry.setValue(entry.getValue()-3*count);
        }
        for(int i=1;i<m-2;i++){
            while(arr.getOrDefault(i, 0)>0 && arr.getOrDefault(i+1, 0)>0 && arr.getOrDefault(i+2, 0)>0){
                triplets++;
                arr.put(i,arr.get(i)-1);
                arr.put(i,arr.get(i+1)-1);
                arr.put(i,arr.get(i+2)-1);
            }
        }
        System.out.println(triplets);
    }
}
