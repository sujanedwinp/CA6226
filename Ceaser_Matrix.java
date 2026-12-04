import java.util.Scanner;

public class Ceaser_Matrix{
    public static void main(String args[]){
        String sen="1; Aa Gg Kk Yy Zz {|[\\^";
    
        for(int i=0; i<sen.length(); i++){
            int LetterIndex[]=get_Index(sen.charAt(i));
            if (LetterIndex[0]!=-1) {
                System.out.println((char)LetterIndex[1]+ " : " + LetterIndex[2]);
            }
        }
    
    }
    
    static int[] get_Index(char c){
        int index[] = new int[3];
        index[0]=-1;
        index[1]=(int)c;
        index[2]=(int)c;
        int cal1=index[1]-(int)'A';
        int cal2=(int)'Z' - index[1];

        if (cal1>=0 && cal2>=-32){
            if (cal2>=-32 && cal2<=-7) {
                index[0]=1;
                index[2]-=97;
            } else if (cal2>=0){
                index[0]=0;
                index[2]=cal1;
            }
        }
    
        return index;
    
    }
}

