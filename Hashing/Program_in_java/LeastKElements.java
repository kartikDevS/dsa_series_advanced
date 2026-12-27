import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class LeastKElements {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        Set<Integer> elements=new HashSet<>();
        for(int i=0;i<n;i++){
            elements.add(sc.nextInt());
        }
        int k=sc.nextInt();
        List<Integer>values=new ArrayList<>(elements);
        Collections.sort(values);
        List<Integer>result=new ArrayList<>();
        for(int i=0;i<k;i++){
            result.add(values.get(i));
        }
        result.sort(Collections.reverseOrder());

        for(int i=0;i<k;i++){
            System.out.print(result.get(i)+" ");
        }
    }
}
