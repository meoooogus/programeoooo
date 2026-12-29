import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int[] arr = new int[9];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = Integer.parseInt(br.readLine().trim());
        }
        int idx = 0;
        int max = arr[idx];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                idx = i;
                max = arr[idx];
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append(max).append('\n').append(idx+1);
        System.out.println(sb);
    }
}
