public class P02_CeaserCipher {
    static char CIPHERINDEX[]={'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'};
    public static void main(String args[]){
        String str= "PLAIN";
        String cText = "";
        String dText="";
        int key = 4;
        int index = -1;
        int shift=-1;

        for (int i=0; i<str.length(); i++) {
            index=getIndexOf(str.charAt(i));
            shift = (index+key) % 26;
            cText+=CIPHERINDEX[shift];
        }

        for (int i=0; i<str.length(); i++) {
            index=getIndexOf(str.charAt(i));
            shift = ((index - key) % 26 + 26) % 26;
            dText+=CIPHERINDEX[shift];            
        }

        System.out.println("Encrypted Cipher: " + cText);
        System.out.println("Decrypted Text: " + dText);
    }

    // static char alphabet()
    static int getIndexOf(char c){
        for(int i=0; i<=25; i++){
            if (c == CIPHERINDEX[i]){
                return i;
            }
        }
        return -1;
    }
}
