import java.util.Scanner;

public class P01_CryptMess {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter Message");
        String msg = in.nextLine();
        int shift = 0xFACA%26;
        String eMsg=crypt(msg, shift);
        System.out.println("Encrypted: "+eMsg);
        System.out.println("Decrypted: "+crypt(eMsg, -shift));
        System.out.println("Shift: "+shift);
        in.close();
    }
    
    static String crypt(String msg, int shift){
        String newMsg="";
        for (char c : msg.toCharArray()) {
            newMsg+=(char)((int)c+shift);
        }
        return newMsg;
    }
}
