import java.util.*;
import java.util.regex.*;
import java.io.*;

public class patternScanner {

    public static List<Integer> kmpSearch(String text, String pattern) {
        List<Integer> positions = new ArrayList<>();
        int[] lps = computeLPSArray(pattern);
        int i = 0, j = 0;
        int n = text.length(), m = pattern.length();

        while (i < n) {
            if (text.charAt(i) == pattern.charAt(j)) {
                i++; j++;
                if (j == m) {
                    positions.add(i - j);
                    j = lps[j - 1];
                }
            } else {
                if (j != 0) j = lps[j - 1];
                else i++;
            }
        }
        return positions;
    }

    private static int[] computeLPSArray(String pattern) {
        int m = pattern.length();
        int[] lps = new int[m];
        int len = 0, i = 1;
        while (i < m) {
            if (pattern.charAt(i) == pattern.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            } else {
                if (len != 0) len = lps[len - 1];
                else {
                    lps[i] = 0;
                    i++;
                }
            }
        }
        return lps;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Enter a very long string:");
        StringBuilder inputBuilder = new StringBuilder();

        String line;
        while ((line = reader.readLine()) != null && !line.isEmpty()) {
            inputBuilder.append(line);
        }

        String text = inputBuilder.toString();

        System.out.println("Enter the pattern to search:");
        String pattern = reader.readLine();

        long start = System.nanoTime();
        List<Integer> matches = kmpSearch(text, pattern);
        long end = System.nanoTime();

        System.out.println("KMP Search: " + matches.size() + " matches found in " + (end - start) / 1e6 + " ms");

        // Optional: show first few match positions
        System.out.println("First few match positions: " + matches.subList(0, Math.min(10, matches.size())));
    }
}
