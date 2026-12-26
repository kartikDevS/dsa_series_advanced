import java.util.*;

class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
    }
}

public class MergeLinkedList {
    static Node append(Node head,int data){
        if(head==null){
            return new Node(data);
        }
        Node tmp=head;
        while(tmp.next!=null){
            tmp=tmp.next;
        }
        tmp.next=new Node(data);
        return head;
    }

    static Node mergeList(Node l1, Node l2){
        Node dummy= new Node(0);
        Node tail=dummy;
        while(l1!=null && l2!=null){
            if(l1.data<=l2.data){
                tail.next=l1;
                l1=l1.next;
            }
            else{
                tail.next=l2;
                l2=l2.next;
            }
            tail=tail.next;
        }
        tail.next=(l1!=null?l1:l2);
        return dummy.next;
    }

    static void printList(Node head){
        Node tmp=head;
        while(tmp!=null){
            System.out.print(tmp.data+"->");
            tmp=tmp.next;
        }
        System.out.println("null");
    }
    
    public static void main(String[] args) {
        Node list1=null;
        Node list2=null;
        int n, m;
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter number of elements in list 1: ");
        n=sc.nextInt();
        System.out.print("Enter number of elements in list 2: ");
        m=sc.nextInt();
        System.out.println("Enter elements of list1:-");
        for(int i=0;i<n;i++){
            System.out.print("Enter "+i+" element: ");
            int data=sc.nextInt();
            list1=append(list1,data);
        }
        System.out.println("Enter elements of list2:-");
        for(int i=0;i<m;i++){
            System.out.print("Enter "+i+" element: ");
            int data=sc.nextInt();
            list2=append(list2,data);
        }
        Node list3=mergeList(list1,list2);
        System.out.print("List3: ");
        printList(list3);
    }
}
