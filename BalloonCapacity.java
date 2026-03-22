import java.util.Scanner;

public class BalloonCapacity {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int[] weights = new int[n];

        for (int i = 0; i < n; i++) {
            weights[i] = scanner.nextInt();
        }

        int totalWeight = 0;
        int peopleCount = 0;

        for (int i = 0; i < n; i++) {
            if (totalWeight + weights[i] > 200) {
                break;
            }
            totalWeight += weights[i];
            peopleCount++;
        }

        System.out.println(peopleCount);
        scanner.close();
    }
}
