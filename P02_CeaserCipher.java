import java.util.Scanner;
public class P02_CeaserCipher {
    static String CIPIN="ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    public static void main(String args[]){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter word");
        String str= in.next();
        System.out.println("Enter shift count");
        int key = in.nextInt();

        String cText = "";
        String dText="";
        int index = -1;
        int shift=-1;

        // for (int i=0; i<str.length(); i++) {
        //     index=getIndexOf(str.charAt(i));
        //     shift = (index+key) % 26;
        //     cText+=CIPIN.charAt(shift);
        // }

        for (int i=0; i<sText.length(); i++) {
            index=getIndexOf(str.charAt(i));
            shift = ((index - key) % 26 + 26) % 26;
            dText+=CIPIN.charAt(shift);            
        }

        // System.out.println("Encrypted Cipher: " + cText);
        System.out.println("Decrypted Text: " + dText);

        in.close();
    }

    // static char alphabet()
    static int getIndexOf(char c){
        for(int i=0; i<=25; i++){
            if (c == CIPIN.charAt(i)){
                return i;
            }
        }
        return -1;
    }
}
