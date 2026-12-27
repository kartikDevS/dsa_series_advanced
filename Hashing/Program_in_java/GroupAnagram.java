import java.util.*;

class GroupAnagram{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        String[] words=new String[n];
        for(int i=0;i<n;i++){
            words[i]=sc.next();
        }
        HashMap<String,List<String>>groups=new HashMap<>();
        for(String word: words){
            char[] c=word.toCharArray();
            Arrays.sort(c);
            String key=new String(c);
            groups.computeIfAbsent(key,k->new ArrayList<>()).add(word);
        }
        List<List<String>>result=new ArrayList<>(groups.values());
        result.sort((a,b)->a.get(0).compareTo(b.get(0)));

        for(List<String> group: result){
            for(int i=0;i<group.size();i++){
                System.out.print(group.get(i)+" ");
            }
            System.out.println();
        }
    }
}