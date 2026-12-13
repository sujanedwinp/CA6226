public class P04_HillCipher {
    static char CIPHERINDEX[]={'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'};
    public static void main(String args[]){
        String strKey="GYBNQKURP";
        if(strKey.length()!=4 && strKey.length()!=9){
            System.out.println("Invalid key size" );
            System.exit(-1);
        }
        int strKeySize=(strKey.length()==4)?2:3;
        String pText="BATBAT";
        while (pText.length() % strKeySize != 0) pText += 'X';

        int keyArray[][]=getCharArray(strKey, strKeySize, 0);
        printMat("Key Mat:",keyArray, false);

        int pTextArray[][]=getCharArray(pText, 1, strKeySize);
        printMat("\nPlaintext Mat:",pTextArray, true);

        int KxP[][]=matmul(keyArray, pTextArray);
        printMat("\nKxP Mat:", KxP, false);

        int cMat[][]=matmod26(KxP);
        printMat("\ncTextMat", cMat, true);

        System.out.println("\nDet and Inv");
        int detK=detOfK(keyArray);
        int mulInv=mulInv(detK);
        System.out.println(detK +" "+ mulInv);

        int adj[][]=matAdj(keyArray);
        int inv[][]=inverse(adj, mulInv);

        int dMat[][]=matmod26(matmul(inv, cMat));

        System.out.println("\nEncrypted Cipher: ");
        printTextMat(cMat);
        System.out.println("\nDecrypted Text: ");
        printTextMat(dMat);

        System.out.println();
    }

    static int[][] getCharArray(String s, int size, int row){
        int keyArray[][] = (size!=1)? new int[size][size]: new int[row][s.length()/row];
        for (int i = 0; i < s.length(); i++) {
            int ind=getIndexOf(s.charAt(i));
            if(row!=0){
                keyArray[i%row][i/row]=ind;
            } else {
                keyArray[i/size][i%size]=ind;
            }
        }
        return keyArray;
    }

    static int getIndexOf(char c){
        for(int i=0; i<=25; i++){
            if (c == CIPHERINDEX[i]){
                return i;
            }
        }
        return -1;
    }

    static void printMat(String text, int mat[][], boolean type){
        System.out.println(text);
        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[i].length; j++) {
                System.out.print(((type)?CIPHERINDEX[mat[i][j]]+" ":mat[i][j]+" "));
            }
            System.out.println();
        }
    }

    static int[][] matmul(int matA[][], int matB[][]){
        int m = matA.length;
        int n = matA[0].length;
        int p = matB[0].length;

        int newMat[][]=new int[m][p];

        for (int i=0; i<m; i++) {
            for (int k=0; k<n; k++) {
                for (int j = 0; j < p; j++) {
                    newMat[i][j]+=matA[i][k]*matB[k][j];
                }
            }
        }

        return newMat;
    }

    static int[][] matmod26(int mat[][]){
        int m=mat.length;
        int n=mat[0].length;
        int newMat[][]=new int[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                newMat[i][j]=(mat[i][j]%26+26)%26;
            }
        }

        return newMat;
    }

    static int detOfK(int mat[][]){
        int det = mat[0][0] * mat[1][1] - mat[0][1] * mat[1][0];

        if (mat.length==3){
            det=(mat[0][0] * (mat[1][1] * mat[2][2] - mat[1][2] * mat[2][1]))
            - (mat[0][1] * (mat[1][0] * mat[2][2] - mat[1][2] * mat[2][0]))
            + (mat[0][2] * (mat[1][0] * mat[2][1] - mat[1][1] * mat[2][0]));
        }
        det = (det % 26 + 26) % 26;
        return det;
    }

    static int mulInv(int det){
        for (int i = 1; i < 26; i++) {
            if((det*i)%26==1){
                return i;
            }
        }
        System.out.println("No valid mul inv");
        return -1;
    }

    static int[][] matAdj(int mat[][]){
        int size=mat.length;
        int newMat[][]=new int[size][size];
        if(size==2){
            newMat[0][0]=mat[1][1];
            newMat[1][1]=mat[0][0];
            newMat[0][1]=-mat[0][1];
            newMat[1][0]=-mat[1][0];
            return newMat;
        } else {
            newMat[0][0] =   mat[1][1] * mat[2][2] - mat[1][2] * mat[2][1];
            newMat[1][0] = -(mat[1][0] * mat[2][2] - mat[1][2] * mat[2][0]);
            newMat[2][0] =   mat[1][0] * mat[2][1] - mat[1][1] * mat[2][0];
            newMat[0][1] = -(mat[0][1] * mat[2][2] - mat[0][2] * mat[2][1]);
            newMat[1][1] =   mat[0][0] * mat[2][2] - mat[0][2] * mat[2][0];
            newMat[2][1] = -(mat[0][0] * mat[2][1] - mat[0][1] * mat[2][0]);
            newMat[0][2] =   mat[0][1] * mat[1][2] - mat[0][2] * mat[1][1];
            newMat[1][2] = -(mat[0][0] * mat[1][2] - mat[0][2] * mat[1][0]);
            newMat[2][2] =   mat[0][0] * mat[1][1] - mat[0][1] * mat[1][0];
        }
        return newMat;
    }

    static int[][] inverse(int adj[][], int mulInv){
        int size=adj.length;
        int newMat[][]=new int[size][size];
        for (int i = 0; i < size*size; i++) {
            int val=(mulInv*adj[i%size][i/size])%26;
            if(val<0) val+=26;
            newMat[i%size][i/size]=val;
        }
        return newMat;
    }

    static void printTextMat(int mat[][]){
        for (int i = 0; i < mat[0].length; i++) {
            for (int j = 0; j < mat.length; j++) {
                char ch= CIPHERINDEX[mat[j][i]];
                System.out.print(ch);
            }
        }
    }

}
