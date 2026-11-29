public class CircularTour {
    static int tour(int[] petrol, int[] distance) {
        int total = 0, balance = 0, start = 0;

        for (int i = 0; i < petrol.length; i++) {
            balance += petrol[i] - distance[i];
            total += petrol[i] - distance[i];

            if (balance < 0) {
                start = i + 1;
                balance = 0;
            }
        }

        return total >= 0 ? start : -1;
    }

    public static void main(String[] args) {
        int[] petrol = {4, 6, 7, 4};
        int[] distance = {6, 5, 3, 5};

        System.out.println(tour(petrol, distance));
    }
}
