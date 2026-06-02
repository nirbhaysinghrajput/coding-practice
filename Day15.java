// Day 14 - HackerRank (Scope Problem)
// Solved by finding max - min for maximum absolute difference
import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] elements = new int[n];

        for (int i = 0; i < n; i++) {
            elements[i] = sc.nextInt();
        }

        int min = elements[0];
        int max = elements[0];

        for (int num : elements) {
            if (num < min) min = num;
            if (num > max) max = num;
        }

        System.out.println(max - min);
    }
}
