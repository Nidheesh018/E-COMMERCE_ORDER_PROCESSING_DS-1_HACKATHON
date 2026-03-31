import java.io.*;
import java.util.*;

public class AddRecord {

    Scanner sc = new Scanner(System.in);

    class Node {
        int orderid, productid, customerid, quantity, price, priority;
        Node link;

        Node(int o, int p, int c, int q, int pr, int pri) {
            orderid = o; productid = p; customerid = c;
            quantity = q; price = pr; priority = pri;
        }
    }

    Node head = null;

    public void create() {
        System.out.println("ENTER PRODUCT-ID:");
        int productid = sc.nextInt();

        System.out.println("ENTER CUSTOMER-ID:");
        int customerid = sc.nextInt();

        System.out.println("ENTER QUANTITY:");
        int quantity = sc.nextInt();

        System.out.println("ENTER PRICE:");
        int price = sc.nextInt();

        System.out.println("ENTER PRIORITY:");
        int priority = sc.nextInt();

        int orderid = new Random().nextInt(100000);

        Node t = new Node(orderid, productid, customerid, quantity, price, priority);

        if (head == null) head = t;
        else {
            Node temp = head;
            while (temp.link != null) temp = temp.link;
            temp.link = t;
        }

        saveToFile(t);
    }

    public void displayAll() {
        Node temp = head;
        while (temp != null) {
            System.out.println(temp.orderid + " " + temp.productid + " " + temp.priority);
            temp = temp.link;
        }
    }

    void saveToFile(Node t) {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter("list.txt", true));
            bw.write(t.orderid + "," + t.productid + "," + t.customerid + "," + t.quantity + "," + t.price + "," + t.priority);
            bw.newLine();
            bw.close();
        } catch (Exception e) {
            System.out.println("FILE ERROR");
        }
    }
}