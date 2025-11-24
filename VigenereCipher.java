import java.util.ArrayList;
public class VigenereCipher{
    public static void main(String[] args){
        System.out.println(encode(
    }

    public static String encode(String plainText, String keyword){
        String result ="";
        int mickymouse = 0;
        for(int i = 0; i<plainText.length(); i++){
            char c = plainText.charAt(i);
            char newLetter = c;
            char mickymichael = keyword.charAt(mickymouse%keyword.length());
            int mouse = Character.toUpperCase(mickymichael)-65;
            if(Character.isUpperCase(c)){
                int n = c - 65;
                n = (n+mouse)%26;
                newLetter = (char)(n+65);
            }else if(Character.isLowerCase(c)){
                int n = c - 97;
                n = (n+mouse)%26;
                newLetter = (char)(n+97);
            }
            mickymouse++;;
            result += newLetter;
        }
        return result;
    }

    public static String decode(String cipherText, String keyword){
        String result ="";
        int mickymouse = 0;
        for(int i = 0; i<cipherText.length(); i++){
            char c = cipherText.charAt(i);
            char newLetter = c;
            char mickymichael = keyword.charAt(mickymouse%keyword.length());
            int mouse = Character.toUpperCase(mickymichael)-65;
            if(Character.isUpperCase(c)){
                int n = c - 65;
                n = (n-mouse+26)%26;
                newLetter = (char)(n+65);
            }else if(Character.isLowerCase(c)){
                int n = c - 97;
                n = (n-mouse+26)%26;
                newLetter = (char)(n+97);
            }
            mickymouse++;;
            result += newLetter;
        }
        return result;
    }

}
 