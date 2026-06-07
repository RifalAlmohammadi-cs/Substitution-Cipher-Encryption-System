

package csproject;

import java.util.Arrays;
import java.util.List;

public class Substitution {
    private static final Character[] plaintext = { 
        'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 
        'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', 
        'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 
        'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 
        '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 
        ' ','!','@','#','$','%','&','*','(',')','~','{','}' 
    }; 
    private static final Character[] ciphertext = { 
        'l', 'k', 'o', 'c', 'x', 'f', 'p', 'u', 'a', 'v', 'e', 'z', 'h',  
        'b', 'n', 'y', 'm', 'i', 'd', 'g', 'q', 'w', 's', 'r', 'j', 't', 
        'L', 'K', 'O', 'C', 'X', 'F', 'P', 'U', 'A', 'V', 'E', 'Z', 'H',  
        'B', 'N', 'Y', 'M', 'I', 'D', 'G', 'Q', 'W', 'S', 'R', 'J', 'T', 
        '2', '9', '3', '4', '1', '0', '5', '7', '6', '8',  
        ' ',')','(','*','&','&','^','%','$','#','@','!','~' 
    }; 
 
    public String encryption(String text) { 
        String encryptedText = " "; 
        List<Character> plaintextList = Arrays.asList(plaintext); 
        List<Character> ciphertextList = Arrays.asList(ciphertext); 
        for (int i = 0; i < text.length(); i++) { 
            char letter = text.charAt(i); 
            int index = plaintextList.indexOf(letter); 
            encryptedText += ciphertextList.get(index); 
        } 
        return encryptedText; 
    }
     public String decryption(String encryptedText) { 
        String decryptedText = " "; 
        List<Character> plaintextList = Arrays.asList(plaintext); 
        List<Character> ciphertextList = Arrays.asList(ciphertext); 
        
        for (int i = 0; i < encryptedText.length(); i++) { 
            char letter = encryptedText.charAt(i); 
            int index = ciphertextList.indexOf(letter); 
            decryptedText += plaintextList.get(index); 
        } 
        return decryptedText; 
    } 
}
