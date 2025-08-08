package dsa_practice;
import java.util.*;

public class Question1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        int n = sc.nextInt(); // Total monkeys
        int k = sc.nextInt(); // Bananas per monkey
        int j = sc.nextInt(); // Peanuts per monkey
        int m = sc.nextInt(); // Total bananas
        int p = sc.nextInt(); // Total peanuts

       
        if (n <= 0 || k <= 0 || j <= 0 || m < 0 || p < 0) {
            System.out.println("INVALID INPUT");
            return;
        }

        int monkeysDown = 0;

       
        while (m >= k) {
            monkeysDown++;
            m -= k;
        }

        
        while (p >= j) {
            monkeysDown++;
            p -= j;
        }

        
        if ((m > 0 || p > 0) && monkeysDown < n) {
            monkeysDown++;
        }

        
        int monkeysLeft = n - monkeysDown;
        System.out.println("Number of Monkeys left on the Tree:" + monkeysLeft);
    }
}

