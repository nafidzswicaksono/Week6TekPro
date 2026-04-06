package JavaProblems;

import java.util.Arrays;

public class ProblemThree {

    public static void main(String[] args) {
        int arr[] = {12, 4, 3, 1, 9, 657};
        int n = 3; // Mencari elemen terbesar ke-3

        int ans = Arrays.stream(arr)                    // [1] Arrays
                .boxed()                                // [2] boxed()
                .sorted((a, b) -> Integer.compare(b, a)) // Urutkan descending
                .skip(n - 1)                            // [3] skip
                .findFirst()                            // [4] findFirst
                .orElse(0);                             // [5] orElse

        System.out.println("Elemen terbesar ke-" + n + " adalah: " + ans);
    }
}