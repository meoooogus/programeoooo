import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        char[] arr = sc.next().toUpperCase().toCharArray();
        Map<Character, Integer> fm = new HashMap<>();
        for (char ch : arr) {
            fm.put(ch, fm.getOrDefault(ch, 0) + 1);
        }
        int max = 0;
        char answer = '?';
        for (char ch : fm.keySet()) {
            if (fm.get(ch) > max) {
                max = fm.get(ch);
                answer = ch;
            } else if (fm.get(ch) == max) {
                answer = '?';
            }
        }
        System.out.println(answer);
    }
}
