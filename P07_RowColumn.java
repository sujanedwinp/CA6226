import java.util.Scanner;

public class P07_RowColumn {
    static char rcMAT[][];

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        // String sen = "KILLCORONAVIRUSATTWELVEAMTOMMORROW";
        System.out.println("Enter sentence without spaces.");
        String sen = in.next();

        System.out.println("Enter number of complex keys");
        int size=in.nextInt();
        System.out.println("Enter Keys of only positives numbers, one by one:");
        // int key[] = {3, 1, 26, 17, 8};
        int key[]=new int[size];
        for (int i = 0; i < size; i++) {
            key[i]=in.nextInt();
        }
        int dKey[] = key.clone();

        int rows = (sen.length() + key.length - 1) / key.length;

        // ENCRYPTION
        rcMAT = new char[rows][key.length];

        fillMat(sen);
        printMat("\nEncrypt Matrix", rcMAT, key);
        rcMAT = transpose(rcMAT);
        sortMat(key, null);

        String cipher = getText(rcMAT);

        System.out.println("\nEncrypted: " + cipher);

        // DECRYPTION

        rcMAT = new char[key.length][rows];

        fillMat(cipher);
        restoreMat(dKey);
        rcMAT = transpose(rcMAT);
        printMat("\nDecrypted Matrix", rcMAT, dKey);

        String plain = getText(rcMAT);

        System.out.println("\nDecrypted: " + plain);

        in.close();
    }

    static void fillMat(String sen) {
        for (int i = 0; i < rcMAT.length * rcMAT[0].length; i++) {
            rcMAT[i / rcMAT[0].length][i % rcMAT[0].length] =
                (i < sen.length()) ? sen.charAt(i) : 'X';
        }
    }

    static char[][] transpose(char mat[][]) {
        char temp[][] = new char[mat[0].length][mat.length];

        for (int i = 0; i < mat.length * mat[0].length; i++) {
            temp[i % mat[0].length][i / mat[0].length] =
                mat[i / mat[0].length][i % mat[0].length];
        }

        return temp;
    }

    static void sortMat(int key[], int order[]) {
        for (int i = 0; i < key.length - 1; i++) {
            for (int j = 0; j < key.length - i - 1; j++) {
                if (key[j] > key[j + 1]) {
                    int t = key[j];
                    key[j] = key[j + 1];
                    key[j + 1] = t;

                    if (order == null) {
                        char temp[] = rcMAT[j];
                        rcMAT[j] = rcMAT[j + 1];
                        rcMAT[j + 1] = temp;
                    } else {
                        t = order[j];
                        order[j] = order[j + 1];
                        order[j + 1] = t;
                    }
                }
            }
        }
    }

    static void restoreMat(int key[]) {
        int order[] = new int[key.length];

    for (int i = 0; i < key.length; i++) {
        order[i] = i;
    }

        sortMat(key, order);

        char temp[][] = new char[rcMAT.length][rcMAT[0].length];
        for (int i = 0; i < rcMAT.length; i++) {
            temp[order[i]] = rcMAT[i];
        }

        rcMAT = temp;
    }

    static String getText(char mat[][]) {
        String text = "";

        for (int i = 0; i < mat.length * mat[0].length; i++) {
            text += mat[i / mat[0].length][i % mat[0].length];
        }

        return text;
    }

    static void printMat(char mat[][]) {
        for (int i = 0; i < mat.length; i++) {
            System.out.println(mat[i]);
        }
    }

    static void printMat(String sen, char mat[][], int key[]){
        System.out.println(sen);
        for (int i : key) {
            System.out.print(i+ " |");
        }
        System.out.println();
        for (char chs[] : mat) {
            for (char ch : chs) {
                System.out.print(ch+ " |");
            }
            System.out.println();
        }
    }
}
