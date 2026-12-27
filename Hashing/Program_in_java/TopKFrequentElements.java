import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class TopKFrequentElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) {
            sc.close();
            return;
        }

        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        if (!sc.hasNextInt()) {
            sc.close();
            return;
        }
        int k = sc.nextInt();

        Map<Integer, Integer> freq = new LinkedHashMap<>();
        Map<Integer, Integer> firstIndex = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int x = arr[i];
            freq.put(x, freq.getOrDefault(x, 0) + 1);
            firstIndex.putIfAbsent(x, i);
        }

        List<Integer> order = new ArrayList<>(freq.keySet());
        order.sort((a, b) -> {
            int freqCmp = Integer.compare(freq.get(b), freq.get(a));
            if (freqCmp != 0) {
                return freqCmp;
            }
            return Integer.compare(firstIndex.get(a), firstIndex.get(b));
        });

        int limit = Math.min(k, order.size());
        for (int i = 0; i < limit; i++) {
            if (i > 0) {
                System.out.print(" ");
            }
            System.out.print(order.get(i));
        }
        System.out.println();

        sc.close();
    }
}
