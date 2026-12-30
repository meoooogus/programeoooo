import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String str = br.readLine();
        StringBuilder answer = new StringBuilder();
        boolean inTag = false;
        StringBuilder word = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (inTag) {
                word.append(c);
                if (c == '>') {
                    answer.append(word);
                    word.setLength(0);
                    inTag = false;
                }
            } else {
                if (c == '<') {
                    answer.append(word.reverse());
                    word.setLength(0);
                    word.append(c);
                    inTag = true;
                } else if (c == ' ') {
                    answer.append(word.reverse()).append(c);
                    word.setLength(0);
                } else {
                    word.append(c);
                }
            }
        }
        if (!inTag) answer.append(word.reverse());
        System.out.println(answer);
    }
}