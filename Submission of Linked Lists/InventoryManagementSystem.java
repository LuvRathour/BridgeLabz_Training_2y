import java.util.Scanner;

class InventoryManagementSystem {

    static class Node {
        int id, quantity;
        String name;
        double price;
        Node next;

        Node(int i, String n, int q, double p) {
            id = i;
            name = n;
            quantity = q;
            price = p;
        }
    }

    Node head = null;

    void add(int id, String name, int quantity, double price, int pos) {
        Node n = new Node(id, name, quantity, price);

        if (pos <= 1 || head == null) {
            n.next = head;
            head = n;
            return;
        }

        Node temp = head;

        for (int i = 1; i < pos - 1 && temp.next != null; i++)
            temp = temp.next;

        n.next = temp.next;
        temp.next = n;
    }

    void remove(int id) {
        if (head == null)
            return;

        if (head.id == id) {
            head = head.next;
            System.out.println("Item removed");
            return;
        }

        Node temp = head;

        while (temp.next != null && temp.next.id != id)
            temp = temp.next;

        if (temp.next != null) {
            temp.next = temp.next.next;
            System.out.println("Item removed");
        } else {
            System.out.println("Item not found");
        }
    }

    void updateQuantity(int id, int q) {
        Node temp = head;

        while (temp != null) {
            if (temp.id == id) {
                temp.quantity = q;
                System.out.println("Quantity updated");
                return;
            }
            temp = temp.next;
        }

        System.out.println("Item not found");
    }

    void search(String key) {
        Node temp = head;

        while (temp != null) {
            if (String.valueOf(temp.id).equals(key)
                    || temp.name.equalsIgnoreCase(key)) {
                System.out.println(temp.id + " " + temp.name
                        + " " + temp.quantity + " " + temp.price);
            }
            temp = temp.next;
        }
    }

    void totalValue() {
        double total = 0;
        Node temp = head;

        while (temp != null) {
            total += temp.price * temp.quantity;
            temp = temp.next;
        }

        System.out.println("Total Inventory Value: " + total);
    }

    void sort(boolean byPrice, boolean ascending) {
        if (head == null)
            return;

        for (Node i = head; i != null; i = i.next) {
            for (Node j = i.next; j != null; j = j.next) {
                int cmp;

                if (byPrice)
                    cmp = Double.compare(i.price, j.price);
                else
                    cmp = i.name.compareToIgnoreCase(j.name);

                if ((!ascending && cmp < 0) || (ascending && cmp > 0)) {
                    int id = i.id;
                    i.id = j.id;
                    j.id = id;

                    String name = i.name;
                    i.name = j.name;
                    j.name = name;

                    int q = i.quantity;
                    i.quantity = j.quantity;
                    j.quantity = q;

                    double price = i.price;
                    i.price = j.price;
                    j.price = price;
                }
            }
        }

        display();
    }

    void display() {
        Node temp = head;

        while (temp != null) {
            System.out.println(temp.id + " " + temp.name
                    + " " + temp.quantity + " " + temp.price);
            temp = temp.next;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        InventoryManagementSystem list = new InventoryManagementSystem();

        while (true) {
            System.out.println("\n1.Add 2.Remove 3.Update Quantity");
            System.out.println("4.Search 5.Total Value 6.Sort Name");
            System.out.println("7.Sort Price 8.Display 9.Exit");

            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1:
                    System.out.print("Item ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Item Name: ");
                    String n = sc.nextLine();

                    System.out.print("Quantity: ");
                    int q = sc.nextInt();

                    System.out.print("Price: ");
                    double p = sc.nextDouble();

                    System.out.print("Position: ");
                    int pos = sc.nextInt();

                    list.add(id, n, q, p, pos);
                    break;

                case 2:
                    System.out.print("Item ID: ");
                    list.remove(sc.nextInt());
                    break;

                case 3:
                    System.out.print("Item ID: ");
                    id = sc.nextInt();

                    System.out.print("New Quantity: ");
                    q = sc.nextInt();

                    list.updateQuantity(id, q);
                    break;

                case 4:
                    System.out.print("Item ID or Name: ");
                    list.search(sc.nextLine());
                    break;

                case 5:
                    list.totalValue();
                    break;

                case 6:
                    System.out.print("1.Ascending 2.Descending: ");
                    list.sort(false, sc.nextInt() == 1);
                    break;

                case 7:
                    System.out.print("1.Ascending 2.Descending: ");
                    list.sort(true, sc.nextInt() == 1);
                    break;

                case 8:
                    list.display();
                    break;

                case 9:
                    return;
            }
        }
    }
}
