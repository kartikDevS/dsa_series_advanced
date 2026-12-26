
import java.util.*;


class SearchInSortedArray {
    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number of elements: ");
        int n=sc.nextInt();
        Integer[] arr=new Integer[n];
        for(int i=0;i<n;i++){
            System.out.print("Enter "+ i +" element: ");
            arr[i]=sc.nextInt();
        }
        ArrayList<Integer>Arr=new ArrayList<>(List.of(arr));
        System.out.print("Enter the number of rotations to perform: ");
        int k=sc.nextInt();
        int m=k%n;
        Collections.rotate(Arr,m);
        System.out.print("After rotating: ");
        for(int i=0;i<n;i++){
            System.out.print(Arr.get(i)+" ");
        }
        System.out.println();
        System.out.println("Enter element to find: ");
        int key=sc.nextInt();

        int left=0;
        int right=m-1;
        int lans=-1;
        while(left<=right){
            int mid=(left+right)/2;
            if(Arr.get(mid)==key){
                lans=mid;
                break;
            }
            else if(Arr.get(mid)<key)left=mid+1;
            else right=mid-1;
        }

        left=m;
        right=n-1;
        int rans=-1;
        while(left<=right){
            int mid=(left+right)/2;
            if(Arr.get(mid)==key){
                rans=mid;
                break;
            }
            else if(Arr.get(mid)<key)left=mid+1;
            else right=mid-1;
        }
        sc.close();
        if(lans!=-1){
            System.out.println("Element found at "+lans);
        }
        else if(rans!=-1){
            System.out.println("Element found at "+rans);
        }
        else{
            System.out.println("Element not found.");
        }
    }
}