import java.util.Scanner;

class CircularTaskScheduler {

    static class Node {
        int id, priority;
        String name, dueDate;
        Node next;

        Node(int i, String n, int p, String d) {
            id = i;
            name = n;
            priority = p;
            dueDate = d;
        }
    }

    Node head = null;
    Node current = null;

    void add(int id, String name, int priority, String date, int pos) {
        Node n = new Node(id, name, priority, date);

        if (head == null) {
            head = n;
            n.next = head;
            current = head;
            return;
        }

        if (pos <= 1) {
            Node temp = head;

            while (temp.next != head)
                temp = temp.next;

            n.next = head;
            temp.next = n;
            head = n;
            return;
        }

        Node temp = head;

        for (int i = 1; i < pos - 1 && temp.next != head; i++)
            temp = temp.next;

        n.next = temp.next;
        temp.next = n;
    }

    void remove(int id) {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        Node temp = head, prev = null;

        do {
            if (temp.id == id) {
                if (temp == head && temp.next == head) {
                    head = null;
                    current = null;
                    return;
                }

                if (prev == null) {
                    Node last = head;

                    while (last.next != head)
                        last = last.next;

                    head = head.next;
                    last.next = head;
                } else {
                    prev.next = temp.next;
                }

                if (current == temp)
                    current = temp.next;

                System.out.println("Task removed");
                return;
            }

            prev = temp;
            temp = temp.next;

        } while (temp != head);

        System.out.println("Task not found");
    }

    void viewCurrent() {
        if (current == null) {
            System.out.println("No tasks");
            return;
        }

        System.out.println(current.id + " " + current.name
                + " " + current.priority + " " + current.dueDate);
    }

    void nextTask() {
        if (current != null) {
            current = current.next;
            viewCurrent();
        }
    }

    void display() {
        if (head == null) {
            System.out.println("No tasks");
            return;
        }

        Node temp = head;

        do {
            System.out.println(temp.id + " " + temp.name
                    + " " + temp.priority + " " + temp.dueDate);
            temp = temp.next;
        } while (temp != head);
    }

    void search(int priority) {
        if (head == null)
            return;

        Node temp = head;

        do {
            if (temp.priority == priority)
                System.out.println(temp.id + " " + temp.name
                        + " " + temp.dueDate);

            temp = temp.next;
        } while (temp != head);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CircularTaskScheduler list = new CircularTaskScheduler();

        while (true) {
            System.out.println("\n1.Add 2.Remove 3.Current Task");
            System.out.println("4.Next Task 5.Display 6.Search Priority 7.Exit");

            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1:
                    System.out.print("Task ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Task Name: ");
                    String n = sc.nextLine();

                    System.out.print("Priority: ");
                    int p = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Due Date: ");
                    String d = sc.nextLine();

                    System.out.print("Position: ");
                    int pos = sc.nextInt();

                    list.add(id, n, p, d, pos);
                    break;

                case 2:
                    System.out.print("Task ID: ");
                    list.remove(sc.nextInt());
                    break;

                case 3:
                    list.viewCurrent();
                    break;

                case 4:
                    list.nextTask();
                    break;

                case 5:
                    list.display();
                    break;

                case 6:
                    System.out.print("Priority: ");
                    list.search(sc.nextInt());
                    break;

                case 7:
                    return;
            }
        }
    }
}
