import java.util.Scanner;

class MovieManagementSystem {

    static class Node {
        String title, director;
        int year;
        double rating;
        Node prev, next;

        Node(String t, String d, int y, double r) {
            title = t;
            director = d;
            year = y;
            rating = r;
        }
    }

    Node head = null;
    Node tail = null;

    void add(String t, String d, int y, double r, int pos) {
        Node n = new Node(t, d, y, r);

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

        System.out.println("Movie added");
    }

    void remove(String title) {
        Node temp = head;

        while (temp != null && !temp.title.equalsIgnoreCase(title))
            temp = temp.next;

        if (temp == null) {
            System.out.println("Movie not found");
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

        System.out.println("Movie removed");
    }

    void search(String key) {
        Node temp = head;

        while (temp != null) {
            if (temp.director.equalsIgnoreCase(key)
                    || String.valueOf(temp.rating).equals(key)) {
                displayMovie(temp);
            }

            temp = temp.next;
        }
    }

    void updateRating(String title, double rating) {
        Node temp = head;

        while (temp != null) {
            if (temp.title.equalsIgnoreCase(title)) {
                temp.rating = rating;
                System.out.println("Rating updated");
                return;
            }

            temp = temp.next;
        }

        System.out.println("Movie not found");
    }

    void displayMovie(Node temp) {
        System.out.println(temp.title + " | " + temp.director
                + " | " + temp.year + " | " + temp.rating);
    }

    void displayForward() {
        Node temp = head;

        while (temp != null) {
            displayMovie(temp);
            temp = temp.next;
        }
    }

    void displayReverse() {
        Node temp = tail;

        while (temp != null) {
            displayMovie(temp);
            temp = temp.prev;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MovieManagementSystem list = new MovieManagementSystem();

        while (true) {
            System.out.println("\n1.Add Movie 2.Remove Movie");
            System.out.println("3.Search Director/Rating 4.Update Rating");
            System.out.println("5.Forward Display 6.Reverse Display 7.Exit");

            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1:
                    System.out.print("Movie Title: ");
                    String t = sc.nextLine();

                    System.out.print("Director: ");
                    String d = sc.nextLine();

                    System.out.print("Release Year: ");
                    int y = sc.nextInt();

                    System.out.print("Rating: ");
                    double r = sc.nextDouble();

                    System.out.print("Position: ");
                    int pos = sc.nextInt();

                    list.add(t, d, y, r, pos);
                    break;

                case 2:
                    System.out.print("Movie Title: ");
                    list.remove(sc.nextLine());
                    break;

                case 3:
                    System.out.print("Director or Rating: ");
                    list.search(sc.nextLine());
                    break;

                case 4:
                    System.out.print("Movie Title: ");
                    t = sc.nextLine();

                    System.out.print("New Rating: ");
                    r = sc.nextDouble();

                    list.updateRating(t, r);
                    break;

                case 5:
                    list.displayForward();
                    break;

                case 6:
                    list.displayReverse();
                    break;

                case 7:
                    return;
            }
        }
    }
}
