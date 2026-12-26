import java.util.Arrays;
import java.util.Scanner;

public class MergeSortedArray {
    static int[] readInputLine(Scanner sc){
        String line="";
        while(sc.hasNextLine()){
            line=sc.nextLine();
            if(!line.isEmpty())break;
        }
        if(line.isEmpty())return new int[0];
        String[] parts=line.split("\\s+");
        int[] res=new int[parts.length];
        for(int i=0;i<parts.length;i++){
            res[i]=Integer.parseInt(parts[i]);
        }
        return res;
    }
    
    public static void main(String[] args) {
        System.out.println("Enter string: ");
        Scanner sc=new Scanner(System.in);
        int[] A=readInputLine(sc);
        int m=sc.nextInt();
        int[] B=readInputLine(sc);
        int n=sc.nextInt();
        int i=m-1, j=n-1, k=n+m-1;
        while(i>=0 && j>=0){
            if(A[i]>=B[j]){
                A[k--]=A[i--];
            }
            else{
                A[k--]=B[j--];
            }
        }
        while(j>=0){
            A[k--]=B[j--];
        }
        System.out.println(Arrays.toString(A));
        sc.close();
    }
}
