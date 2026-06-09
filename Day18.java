// Day 18 - HackerRank Java Exceptions
// Implemented custom exception handling for power(n, p).
import java.io.*;
import java.util.*;

class Calculator {
    int power(int n, int p) throws Exception {
        if (n < 0 || p < 0) {
            throw new Exception("n and p should be non-negative");
        }
        return (int) Math.pow(n, p);
    }
}

public class Solution {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int T = in.nextInt();
        Calculator myCalculator = new Calculator();

        while (T-- > 0) {
            int n = in.nextInt();
            int p = in.nextInt();

            try {
                System.out.println(myCalculator.power(n, p));
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
