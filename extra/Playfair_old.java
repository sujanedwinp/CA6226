package extra;
import java.util.Scanner;

public class Playfair_old {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String lower = "abcdefghijklmnopqrstuvwxyz";
        String alpha = "ABCDEFGHIKLMNOPQRSTUVWXYZ";
        char[][] matrix = new char[5][5];
        int count = 0;

        System.out.print("Enter keyword: ");
        String source = sc.nextLine() + alpha;
        for (int i = 0; i < source.length() && count < 25; i++) {
            char ch = source.charAt(i);
            boolean isLetter = false;
            for (int j = 0; j < 26; j++) {
                if (lower.charAt(j) == ch) ch = upper.charAt(j);
                if (upper.charAt(j) == ch) { isLetter = true; break; }
            }
            if (ch == 'J') ch = 'I';
            boolean found = false;
            for (int r = 0; r < 5; r++)
                for (int c = 0; c < 5; c++)
                    if (matrix[r][c] == ch) found = true;
            if (isLetter && !found) {
                matrix[count / 5][count % 5] = ch;
                count++;
            }
        }

        System.out.print("Enter plaintext: ");
        String raw = sc.nextLine(), clean = "", prepared = "";
        for (int i = 0; i < raw.length(); i++) {
            char ch = raw.charAt(i);
            for (int j = 0; j < 26; j++) {
                if (lower.charAt(j) == ch) ch = upper.charAt(j);
                if (upper.charAt(j) == ch) {
                    if (ch == 'J') ch = 'I';
                    clean += ch;
                    break;
                }
            }
        }
        for (int i = 0; i < clean.length();) {
            char a = clean.charAt(i);
            if (i + 1 < clean.length() && a != clean.charAt(i + 1)) {
                prepared += "" + a + clean.charAt(i + 1);
                i += 2;
            } else {
                prepared += "" + a + (a == 'X' ? 'Z' : 'X');
                i++;
            }
        }

        String encrypted = "";
        for (int i = 0; i < prepared.length(); i += 2) {
            char a = prepared.charAt(i), b = prepared.charAt(i + 1);
            int r1 = 0, c1 = 0, r2 = 0, c2 = 0;
            for (int r = 0; r < 5; r++)
                for (int c = 0; c < 5; c++) {
                    if (matrix[r][c] == a) { r1 = r; c1 = c; }
                    if (matrix[r][c] == b) { r2 = r; c2 = c; }
                }
            if (r1 == r2)
                encrypted += "" + matrix[r1][(c1 + 1) % 5] + matrix[r2][(c2 + 1) % 5];
            else if (c1 == c2)
                encrypted += "" + matrix[(r1 + 1) % 5][c1] + matrix[(r2 + 1) % 5][c2];
            else
                encrypted += "" + matrix[r1][c2] + matrix[r2][c1];
        }

        String decrypted = "";
        for (int i = 0; i < encrypted.length(); i += 2) {
            char a = encrypted.charAt(i), b = encrypted.charAt(i + 1);
            int r1 = 0, c1 = 0, r2 = 0, c2 = 0;
            for (int r = 0; r < 5; r++)
                for (int c = 0; c < 5; c++) {
                    if (matrix[r][c] == a) { r1 = r; c1 = c; }
                    if (matrix[r][c] == b) { r2 = r; c2 = c; }
                }
            if (r1 == r2)
                decrypted += "" + matrix[r1][(c1 + 4) % 5] + matrix[r2][(c2 + 4) % 5];
            else if (c1 == c2)
                decrypted += "" + matrix[(r1 + 4) % 5][c1] + matrix[(r2 + 4) % 5][c2];
            else
                decrypted += "" + matrix[r1][c2] + matrix[r2][c1];
        }

        System.out.println("Prepared text: " + prepared);
        System.out.println("Encrypted text: " + encrypted);
        System.out.println("Decrypted text: " + decrypted);
        sc.close();
    }
}
