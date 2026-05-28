// Day 11 HackerRank: Convert a decimal number to binary and find maximum consecutive 1s
// Binary representation helps track groups of consecutive bits using loops or string traversal
import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;
import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.toList;



public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(bufferedReader.readLine().trim());
        
        int count = 0;
        int max = 0;
        while(n > 0){
            int temp = n%2;
            if(temp == 1) count++;
            else{
                max = Math.max(count , max);
                count = 0;
            }
            n = n/2;
        }
        max = Math.max(count , max);
        System.out.println(max);
        
        bufferedReader.close();
    }
}
