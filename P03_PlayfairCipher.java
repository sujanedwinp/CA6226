import java.util.Scanner;
public class P03_PlayfairCipher {
    static char playfairMatrix[][]= new char[5][5];
    static String alpha="ABCDEFGHIKLMNOPQRSTUVWXYZ";
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter Keyword (A-Z):");
        String key=in.next();
        System.out.println("Enter Plaintext (A-Z)");
        String mess=in.next();
        System.out.println("Enter Dummy char that is not there in plaintext:");
        char fill=in.next().charAt(0);

        createPlayfairMatrix(key);
        System.out.println("Matrix:");
        printMatrix(playfairMatrix);

        String eMess=cryptMes(prepString(mess, fill), 1);
        String dMess=cryptMes(prepString(eMess, fill), -1);
        
        System.out.println("\nEncrypted Message: "+eMess);
        System.out.println(("\nDecrypted Message: "+dMess));
        
        in.close();
    }

    static void createPlayfairMatrix(String key){
        int pos = 0;
        String both=key+alpha;
        for (int i = 0; i < both.length(); i++) {
            char kChar=both.charAt(i);
            if (kChar=='I' || kChar=='J'){
                kChar='I';
            }

            if (getIndexChar(kChar)[0] == -1 && pos < 25) {
                playfairMatrix[pos / 5][pos % 5] = kChar;
                pos++;
            }
        }
    }

    static int[] getIndexChar(char c){
        for(int pos=0; pos<25; pos+=1){
            if (playfairMatrix[pos / 5][pos % 5]==c){
                return new int[]{pos / 5, pos % 5};
            }
        }

        return new int[]{-1, -1};
    }

    static void printMatrix(char[][] mat) {
    for (int row = 0; row < mat.length; row++) {
        for (int col = 0; col < mat[row].length; col++) {
            System.out.print(mat[row][col] + " ");
        }
        System.out.println();
    }
}

    static char[][] prepString(String str, char fill) {
        String newStr="";
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if(ch=='J'){
                ch='I';
            }
            if(i==str.length()-1){
                newStr += ch;
                newStr += fill;
            }  else {
                char next = (str.charAt(i + 1) == 'J') ? 'I' : str.charAt(i + 1);
                if (ch == next) {
                    newStr += ch;
                    newStr += fill;
                } else {
                    newStr += ch;
                    newStr += next;
                    i += 1;
                }
            }
        }

        char messMat[][]=new char[newStr.length()/2][2];
        for(int i=0; i<newStr.length(); i++){
            messMat[i/2][i%2]=newStr.charAt(i);
        }
        return messMat;
    }

    static String cryptMes(char mess[][], int move){
        String cryptString="";
        for(char set[]:mess){
            int a[]=getIndexChar(set[0]);
            int b[]=getIndexChar(set[1]);
            if(a[0]!=b[0] && a[1]!=b[1]){
                cryptString+=playfairMatrix[a[0]][b[1]];
                cryptString+=playfairMatrix[b[0]][a[1]];
            } else if (a[0] == b[0]) {
                cryptString += playfairMatrix[a[0]][(a[1] + move + 5) % 5];
                cryptString += playfairMatrix[b[0]][(b[1] + move + 5) % 5];
            } else {
                cryptString += playfairMatrix[(a[0] + move + 5) % 5][a[1]];
                cryptString += playfairMatrix[(b[0] + move + 5) % 5][b[1]];
            }
        }

        return cryptString;
    }

}
