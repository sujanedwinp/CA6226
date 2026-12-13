import java.util.Scanner;

public class P05_VignereCipher {
    static char CIPHERINDEX[]={'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'};
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter pText with no spaces [A-Z]");
        String pText=in.nextLine();
        System.out.println("Enter Key [A-Z]");
        String key=in.next();
        String compareKey="";
        for (int i = 0; i < pText.length(); i++) {
            compareKey+=key.charAt(i%key.length());
        }
        String cText=crypt(pText, compareKey, true);
        String dText=crypt(cText, compareKey, false);
        System.out.println("Encrypted: "+ cText);
        System.out.println(("Decrypted: "+ dText));
        in.close();
    }

    static String crypt(String ptext, String compareKey, boolean type){
        String newStr="";
        for (int i = 0; i < ptext.length(); i++) {
            int a = getIndexOf(ptext.charAt(i));
            int b = getIndexOf(compareKey.charAt(i));
            int index = (type)?(a+b)%26:((a-b)%26+26)%26;
            newStr+=CIPHERINDEX[index];
        }
        return newStr;
    }
    static int getIndexOf(char ch){
        for (int i = 0; i < CIPHERINDEX.length; i++) {
            if(CIPHERINDEX[i]==ch) return i;
        }
        return -1;
    }
}
