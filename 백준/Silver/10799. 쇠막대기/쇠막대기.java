import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String stick = br.readLine().replace("()", "*");
        char[] arr = stick.toCharArray();
        int answer = 0;
        int sc = 0;
        
        for (char c : arr) {
            if (c == '(') {
                answer++;
                sc++;
            } else if (c == ')') {
                sc--;
            } else if (c == '*') {
                answer += sc;
            }
        }
        System.out.println(answer);
    }
}
// (**)*
// ((*)*)