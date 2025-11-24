import java.util.ArrayList;
public class CaesarCipher{
    public static void main(String[] args){
        String HEDONG = "Migyncgym cn cm nby jyijfy hi ihy wuh cguachy uhsnbcha iz qbi xi nby nbcham hi ihy wuh cguachy";
        int HEXINZU = 6;
        System.out.println(encode(HEDONG, HEXINZU));
        System.out.println(decode(encode(HEDONG, HEXINZU), HEXINZU));
    }

    public static String encode(String plainText, int key){
        String result ="";
        for(int i = 0; i<plainText.length(); i++){
            char c = plainText.charAt(i);
            char newLetter = c;
            if(Character.isUpperCase(c)){
                int n = c - 65;
                n = (n+key)%26;
                newLetter = (char)(n+65);
            }else if(Character.isLowerCase(c)){
                int n = c - 97;
                n = (n+key)%26;
                newLetter = (char)(n+97);
            }
            result += newLetter;
        }
        return result;
    }

    public static String decode(String cipherText, int key){
       String result ="";
        for(int i = 0; i<cipherText.length(); i++){
            char c = cipherText.charAt(i);
            char newLetter = c;
            if(Character.isUpperCase(c)){
                int n = c - 65;
                n = (n-key+26)%26;
                newLetter = (char)(n+65);
            }else if(Character.isLowerCase(c)){
                int n = c - 97;
                n = (n-key+26)%26;
                newLetter = (char)(n+97);
            }
            result += newLetter;
        }
        return result;
        
    }
    
  }