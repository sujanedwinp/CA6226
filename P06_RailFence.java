import java.util.Scanner;

public class P06_RailFence {
    static char railMat[][];
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("\nRail Fence Cipher");
        System.out.println("\nEnter Plaintext:");
        String sen = in.nextLine();
        System.out.println("Enter Depth (>3):");
        int depth = in.nextInt();
        if(depth<3){
            System.err.println("Invalid depth");
            System.exit(-1);
        }
        in.close();

        railMat = new char[depth][sen.length()];
        fillRailDash(sen, depth);
        System.out.println("\nRail Matrix:");
        printMat(railMat);

        char encMat[][] = fillMatLetters(sen, true);
        System.out.println("\nEncrypted Matrix:");
        printMat(encMat);
        String cText = getText(encMat, true);
        System.out.println("\nEncrypted: " + cText);

        char decMat[][] = fillMatLetters(cText, false);
        System.out.println("\nDecrypted Matrix:");
        printMat(decMat);
        String dText = getText(decMat, false);
        System.out.println("\nDecrypted: " + dText);
    }
    static void fillRailDash(String sen, int depth){
        int row=0, dia=1;
        for (int i = 0; i < sen.length(); i++) {
            railMat[row][i]='-';
            if(row==0) dia=1;
            else if(row==depth-1) dia=-1;
            row+=dia;
        }
    }
    static void printMat(char mat[][]){
        for (int row = 0; row < mat.length; row++) {
            for (int col = 0; col < mat[row].length; col++) {
                System.out.print((mat[row][col] == '\0' ? ' ' : mat[row][col]) + " | ");
            }
            System.out.println();
        }
    }
    static char[][] fillMatLetters(String sen, boolean dir) {
        char newMat[][] = railMat;

        int modby = (dir) ? newMat.length : newMat[0].length;
        int pos = 0;

        for (int i = 0; i < newMat.length * newMat[0].length; i++) {
            if (dir && newMat[i % modby][i / modby] == '-') {
                newMat[i % modby][i / modby] = sen.charAt(pos++);
            }
            else if (!dir && newMat[i / modby][i % modby] == '-') {
                newMat[i / modby][i % modby] = sen.charAt(pos++);
            }
        }

        return newMat;
    }
    static String getText(char mat[][], boolean dir) {
        String sen="";
        for (int i = 0; i < mat.length * mat[0].length; i++) {
            char ch = (dir)
                ? mat[i / mat[0].length][i % mat[0].length] // Encryption: row-wise
                : mat[i % mat.length][i / mat.length];      // Decryption: column-wise
            if (ch != '\0') sen+=ch;
        }
        return sen;
    }
}
