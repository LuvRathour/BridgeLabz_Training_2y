import java.util.Stack;

public class StockSpan {
    public static void main(String[] args) {
        int[] price = {100, 80, 60, 70, 60, 75, 85};
        int n = price.length;
        int[] span = new int[n];
        Stack<Integer> s = new Stack<>();

        for (int i = 0; i < n; i++) {
            while (!s.isEmpty() && price[s.peek()] <= price[i]) {
                s.pop();
            }

            span[i] = s.isEmpty() ? i + 1 : i - s.peek();
            s.push(i);
        }

        for (int x : span) {
            System.out.print(x + " ");
        }
    }
}
