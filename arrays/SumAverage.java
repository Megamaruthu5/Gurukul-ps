public class SumAverage {
    public static void main(String[] args) {

        int[] prices = {100, 200, 300, 400, 500};

        int sum = 0;

        for (int i = 0; i < prices.length; i++) {
            sum += prices[i];
        }

        double average = (double) sum / prices.length;

        System.out.println("Total: " + sum);
        System.out.println("Average: " + average);
    }
}