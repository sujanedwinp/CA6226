public class P02_CeaserCipher {
    static char CIPHERINDEX[]="ABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
    public static void main(String args[]){
        String str= "PLAIN";
        String cText = "";
        String dText="";
        int key = 4;
        int index = -1;
        int shift=-1;
        for (char c : str.toCharArray()) {
            index=getIndexOf(c);
            shift = (index+key) % 26;
            cText+=CIPHERINDEX[shift];
        }

        for (char c : cText.toCharArray()) {
            index=getIndexOf(c);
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
