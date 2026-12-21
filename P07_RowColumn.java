// NOT WORKING


// NOT WORKING


// NOT WORKING

public class P07_RowColumn {
    static char rcMAT[][];

    public static void main(String[] args) {
        String sen = "KILLCORONAVIRUSATTWELVEAMTOMMORROW";
        int key[] = {3, 1, 26, 17, 8};
        int dKey[] = key.clone();

        int rows = (sen.length() + key.length - 1) / key.length;

        // ENCRYPTION
        rcMAT = new char[rows][key.length];

        fillMat(sen);
        rcMAT = transpose(rcMAT);
        sortMat(key);

        String cipher = getText(rcMAT);

        System.out.println("Encrypted: " + cipher);

        // DECRYPTION

        rcMAT = new char[key.length][rows];

        fillMat(cipher);
        restoreMat(dKey);
        rcMAT = transpose(rcMAT);

        String plain = getText(rcMAT);

        System.out.println("Decrypted: " + plain);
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

    static void sortMat(int key[]) {
        for (int i = 0; i < key.length - 1; i++) {
            for (int j = 0; j < key.length - i - 1; j++) {
                if (key[j] > key[j + 1]) {
                    int t = key[j];
                    key[j] = key[j + 1];
                    key[j + 1] = t;

                    char temp[] = rcMAT[j];
                    rcMAT[j] = rcMAT[j + 1];
                    rcMAT[j + 1] = temp;
                }
            }
        }
    }

    static void restoreMat(int key[]) {
        int order[] = {0, 1, 2, 3, 4};

        for (int i = 0, end = key.length - 1; end > 0;) {
            if (key[i] > key[i + 1]) {
                int t = key[i];
                key[i] = key[i + 1];
                key[i + 1] = t;

                t = order[i];
                order[i] = order[i + 1];
                order[i + 1] = t;
            }

            if (++i == end) {
                i = 0;
                end--;
            }
        }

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
}
