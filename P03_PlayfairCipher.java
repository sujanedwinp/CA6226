import java.util.Scanner;
public class P03_PlayfairCipher {
    static char playfairMatrix[][]= new char[5][5];
    static char alphaKey[]={'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'};

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter Keyword:");
        String key=in.next();
        System.out.println("Enter Plaintext");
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
    }

    static void createPlayfairMatrix(String key){
        int pos = 0;
        for (int i = 0; i < key.length(); i++) {
            char kChar=key.charAt(i);
            if (kChar=='I' || kChar=='J'){
                kChar='I';
            }

            if (getIndexChar(kChar)[0] == -1 && pos < 25) {
                playfairMatrix[pos / 5][pos % 5] = kChar;
                pos++;
            }
        }

        for (char c : alphaKey) {
            if (getIndexChar(c)[0] == -1 && pos < 25) {
                playfairMatrix[pos / 5][pos % 5] = c;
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
        String newStr=""+str.charAt(0);
        for (int i = 1; i < str.length(); i++) {
            if(str.charAt(i-1)==str.charAt(i)){
                newStr+=fill;
            }
            newStr+=str.charAt(i);
        }

        if(newStr.length()%2!=0){
            newStr+=fill;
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
            int index1[]=getIndexChar(set[0]);
            int index2[]=getIndexChar(set[1]);
            if(index1[0]!=index2[0] && index1[1]!=index2[1]){
                cryptString+=playfairMatrix[index1[0]][index2[1]];
                cryptString+=playfairMatrix[index2[0]][index1[1]];
            } else if (index1[0] == index2[0]) {
                cryptString += playfairMatrix[index1[0]][(index1[1] + move + 5) % 5];
                cryptString += playfairMatrix[index2[0]][(index2[1] + move + 5) % 5];
            } else {
                cryptString += playfairMatrix[(index1[0] + move + 5) % 5][index1[1]];
                cryptString += playfairMatrix[(index2[0] + move + 5) % 5][index2[1]];
            }
        }

        return cryptString;
    }

}
