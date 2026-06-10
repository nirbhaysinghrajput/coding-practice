// Day 19 - Queues and Stacks (HackerRank)
// Palindrome check using Stack and Queue.
import java.io.*;
import java.util.*;

public class Solution {

    Stack<Character> stack = new Stack<>();
    Queue<Character> queue = new LinkedList<>();

    public void pushCharacter(char ch) {
        stack.push(ch);
    }

    public void enqueueCharacter(char ch) {
        queue.add(ch);
    }

    public char popCharacter() {
        return stack.pop();
    }

    public char dequeueCharacter() {
        return queue.remove();
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String input = scan.nextLine();
        scan.close();

        Solution p = new Solution();

        for (char c : input.toCharArray()) {
            p.pushCharacter(c);
            p.enqueueCharacter(c);
        }

        boolean isPalindrome = true;
        for (int i = 0; i < input.length() / 2; i++) {
            if (p.popCharacter() != p.dequeueCharacter()) {
                isPalindrome = false;
                break;
            }
        }

        System.out.println("The word, " + input + ", is "
                + (isPalindrome ? "a palindrome." : "not a palindrome."));
    }
}
