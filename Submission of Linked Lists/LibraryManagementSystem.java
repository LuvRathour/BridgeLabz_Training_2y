import java.util.Scanner;

class LibraryManagementSystem {

    static class Node {
        String title, author, genre;
        int id;
        boolean available;
        Node prev, next;

        Node(String t, String a, String g, int i, boolean av) {
            title = t;
            author = a;
            genre = g;
            id = i;
            available = av;
        }
    }

    Node head = null;
    Node tail = null;
    int count = 0;

    void add(String t, String a, String g, int id, boolean av, int pos) {
        Node n = new Node(t, a, g, id, av);

        if (head == null) {
            head = tail = n;
        } else if (pos <= 1) {
            n.next = head;
            head.prev = n;
            head = n;
        } else {
            Node temp = head;

            for (int i = 1; i < pos - 1 && temp.next != null; i++)
                temp = temp.next;

            n.next = temp.next;
            n.prev = temp;

            if (temp.next != null)
                temp.next.prev = n;
            else
                tail = n;

            temp.next = n;
        }

        count++;
        System.out.println("Book added");
    }

    void remove(int id) {
        Node temp = head;

        while (temp != null && temp.id != id)
            temp = temp.next;

        if (temp == null) {
            System.out.println("Book not found");
            return;
        }

        if (temp.prev != null)
            temp.prev.next = temp.next;
        else
            head = temp.next;

        if (temp.next != null)
            temp.next.prev = temp.prev;
        else
            tail = temp.prev;

        count--;
        System.out.println("Book removed");
    }

    void search(String key) {
        Node temp = head;

        while (temp != null) {
            if (temp.title.equalsIgnoreCase(key)
                    || temp.author.equalsIgnoreCase(key)) {
                System.out.println(temp.id + " " + temp.title
                        + " " + temp.author + " " + temp.genre
                        + " " + temp.available);
            }
            temp = temp.next;
        }
    }

    void update(int id, boolean av) {
        Node temp = head;

        while (temp != null) {
            if (temp.id == id) {
                temp.available = av;
                System.out.println("Availability updated");
                return;
            }
            temp = temp.next;
        }

        System.out.println("Book not found");
    }

    void displayForward() {
        Node temp = head;

        while (temp != null) {
            System.out.println(temp.id + " " + temp.title
                    + " " + temp.author + " " + temp.genre
                    + " " + temp.available);
            temp = temp.next;
        }
    }

    void displayReverse() {
        Node temp = tail;

        while (temp != null) {
            System.out.println(temp.id + " " + temp.title
                    + " " + temp.author + " " + temp.genre
                    + " " + temp.available);
            temp = temp.prev;
        }
    }

    void totalBooks() {
        System.out.println("Total Books: " + count);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LibraryManagementSystem list = new LibraryManagementSystem();

        while (true) {
            System.out.println("\n1.Add 2.Remove 3.Search 4.Update Availability");
            System.out.println("5.Forward 6.Reverse 7.Count Books 8.Exit");

            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1:
                    System.out.print("Book Title: ");
                    String t = sc.nextLine();

                    System.out.print("Author: ");
                    String a = sc.nextLine();

                    System.out.print("Genre: ");
                    String g = sc.nextLine();

                    System.out.print("Book ID: ");
                    int id = sc.nextInt();

                    System.out.print("Available (true/false): ");
                    boolean av = sc.nextBoolean();

                    System.out.print("Position: ");
                    int pos = sc.nextInt();

                    list.add(t, a, g, id, av, pos);
                    break;

                case 2:
                    System.out.print("Book ID: ");
                    list.remove(sc.nextInt());
                    break;

                case 3:
                    System.out.print("Title or Author: ");
                    list.search(sc.nextLine());
                    break;

                case 4:
                    System.out.print("Book ID: ");
                    id = sc.nextInt();

                    System.out.print("Available (true/false): ");
                    av = sc.nextBoolean();

                    list.update(id, av);
                    break;

                case 5:
                    list.displayForward();
                    break;

                case 6:
                    list.displayReverse();
                    break;

                case 7:
                    list.totalBooks();
                    break;

                case 8:
                    return;
            }
        }
    }
}
