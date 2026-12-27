import java.util.*;

class CountFreq{
    public static void main(String[] args){
        HashTable t1=new HashTable(7);
        t1.insert(4);
        t1.insert(2);
        t1.insert(4);
        t1.insert(7);
        t1.insert(2);
        t1.insert(4);
        t1.insert(9);
        t1.printFreq();
    }
}

class Node{
    int data;
    int freq;
    Node(int data,int freq){
        this.data=data;
        this.freq=freq;
    }
}

class HashTable{
    private final int tableSize;
    private final List<LinkedList<Node>>table;
    private final List<Integer>order;

    HashTable(int size){
        tableSize=size;
        table=new ArrayList<>(tableSize);
        for(int i=0;i<tableSize;i++){
            table.add(new LinkedList<>());
        }
        order=new ArrayList<>(); 
    }

    int hash(int x){
        return x%tableSize;
    }

    void insert(int x){
        int index=hash(x);
        for(Node node:table.get(index)){
            if(node.data==x){
                node.freq++;
                return;
            }
        }
        table.get(index).add(new Node(x,1));
        order.add(x);
    }

    int getFreq(int x){
        int index=hash(x);
        for(Node node: table.get(index)){
            if(node.data==x){
                return node.freq;
            }
        }
        return 0;
    }

    void printFreq(){
        for(int num:order){
            System.out.println(num+": "+getFreq(num));
        }
    }
}


