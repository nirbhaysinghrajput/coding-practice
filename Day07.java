// Day 05 - HackerRank String Challenge
// Printed even-indexed and odd-indexed characters using loops in Java
import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        
        Scanner sc = new Scanner(System.in);
        
        int t = sc.nextInt();
        while(t-- > 0) {
            String s = sc.next();
            for(int i = 0; i < s.length(); i += 2) {
                System.out.print(s.charAt(i));
            }
            System.out.print(" ");
            for(int i = 1; i < s.length(); i += 2) {
                System.out.print(s.charAt(i));
            }
            System.out.println();
        }
    }
}
