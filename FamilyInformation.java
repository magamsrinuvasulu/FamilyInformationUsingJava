import java.util.Scanner;
import java.util.LinkedList;
class Node{
    String parentsName;
    String sibilingsName;
    String myName;
    int age;
    String status;
    Node next=null;
    public Node(String parentsName,String sibilingsName,String myName,int age,String status){
        this.parentsName=parentsName;
        this.sibilingsName=sibilingsName;
        this.myName=myName;
        this.age=age;
        this.status=status;
    }
}
class Link{
    Node head;
    public void insert(String parentsName,String sibilingsName,String myName,int age,String status){
        Node newNode=new Node(parentsName,sibilingsName,myName,age,status);
        if(head==null){
            head=newNode;
        }else{
            Node temp=head;
            while(temp.next!=null){
                temp=temp.next;
            }
            temp.next=newNode;
        }
    }
    public void display(){
        Node temp=head;
        while(temp!=null){
            System.out.println("----------------------------------------");
            System.out.println("ParentsName   :"+temp.parentsName);
            System.out.println("sibilingsName :"+temp.sibilingsName);
            System.out.println("myName        :"+temp.myName);
            System.out.println("Age           :"+temp.age);
            System.out.println("Status        :"+temp.status);
            System.out.println("-----------------------------------------");
            temp=temp.next;
        }
    }
}
class FamilyInformation{
    public static void main(String args[]){
        Link link=new Link();
        Scanner sc=new Scanner(System.in);
        char choice;
                do {
            System.out.print("Do you want to insert data? (Y/N): ");
            choice = sc.next().charAt(0);
            sc.nextLine(); // Consume newline
            if (choice == 'Y' || choice == 'y') {
                System.out.print("Enter Parent Name: ");
                String parentsName = sc.nextLine();
                System.out.print("Enter Sibling Name: ");
                String sibilingsName = sc.nextLine();
                System.out.print("Enter Your Name: ");
                String myName = sc.nextLine();
                System.out.print("Enter Age: ");
                int age = sc.nextInt();
                sc.nextLine(); // Consume newline
                System.out.print("Enter Status: ");
                String status = sc.nextLine();
                link.insert(parentsName, sibilingsName, myName, age, status);
            }
        } while (choice != 'N'&& choice != 'n');
        System.out.println("\nFamily Details");
        link.display();
    }
}