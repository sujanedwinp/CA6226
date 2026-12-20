// NOT WORKING


// NOT WORKING


// NOT WORKING
public class P07_RowColumn {
    static char rcMAT[][];

    public static void main(String[] args) {
        String sen = "KILLCORONAVIRUSATTWELVEAMTOMMORROW";
        int key[] = {3, 1, 26, 17, 8};

        int rows = (sen.length() + key.length - 1) / key.length;

        rcMAT = new char[rows][key.length];

        fillMat(sen, key, true);
        printMat(rcMAT);

        System.out.print("Encrypted: ");
        printText(rcMAT, key, true);

        String cipher = "";
        for (int i = 0; i < rows * key.length; i++) {
            int col = getColumn(key, (i / rows) + 1);
            cipher += rcMAT[i % rows][col];
        }

        rcMAT = new char[rows][key.length];

        fillMat(cipher, key, false);

        System.out.print("Decrypted: ");
        printText(rcMAT, key, false);
    }

    static int getColumn(int key[], int rank) {
        for (int i = 0; i < key.length; i++) {
            int count = 0;

            for (int j = 0; j < key.length; j++) {
                if (key[j] < key[i]) {
                    count++;
                }
            }

            if (count == rank - 1) {
                return i;
            }
        }
        return -1;
    }

    static void fillMat(String sen, int key[], boolean dir) {
        int pos = 0;

        for (int i = 0; i < rcMAT.length * rcMAT[0].length; i++) {
            if (dir) {
                rcMAT[i / key.length][i % key.length] =
                    (pos < sen.length()) ? sen.charAt(pos++) : 'X';
            } else {
                int col = getColumn(key, (i / rcMAT.length) + 1);
                rcMAT[i % rcMAT.length][col] = sen.charAt(pos++);
            }
        }
    }

    static void printMat(char mat[][]) {
        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[i].length; j++) {
                System.out.print(mat[i][j] + " ");
            }
            System.out.println();
        }
    }

    static void printText(char mat[][], int key[], boolean dir) {
        for (int i = 0; i < mat.length * mat[0].length; i++) {
            char ch;
            if (dir) {
                int col = getColumn(key, (i / mat.length) + 1);
                ch=mat[i % mat.length][col];
            } else {
                ch=mat[i / key.length][i % key.length];
            }
            System.out.print(ch);
        }
        System.out.println();
    }
}
