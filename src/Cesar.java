
import edu.duke.FileResource;

public class Cesar {

    //Cifrado cesar con desplasamiento positivo.
    public String cesar(String entrada, int key) {

        StringBuilder encrit = new StringBuilder(entrada);
        String abc = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        //-------------------------------------------------------------------------
        String abcCircular = abc.substring(key) + abc.substring(0, key);
        //-------------------------------------------------------------------------
        System.out.println(abcCircular);

        for (int i = 0; i < encrit.length(); i++) {
            // chart = caracter en la posisicon i de entrada.
            char chart = encrit.charAt(i); // P
            // idx= indice de chart en el abcdario
            int idx = abc.indexOf(chart);// P = 16
            if (idx != -1) {
                // newChar = caracter que esta en el idice idx en el abcCircular.
                char newChar = abcCircular.charAt(idx); //
                // renplasa el caracter en la posision i por el newChar
                encrit.setCharAt(i, newChar);
            }
        }
        return encrit.toString();
    }

    //"Cifrado César con soporte para mayúsculas, minúsculas y caracteres especiales"
    public String caesarCipher(String input, int key) {

        StringBuilder encrypted = new StringBuilder();
        key = key % 26;

        for (char ch : input.toCharArray()) {
            if (Character.isUpperCase(ch)) {
                char newChar = (char) ((ch - 'A' + key + 26) % 26 + 'A');
                encrypted.append(newChar);
            } else if (Character.isLowerCase(ch)) {
                char newChar = (char) ((ch - 'a' + key + 26) % 26 + 'a');
                encrypted.append(newChar);
            } else {
                encrypted.append(ch);
            }
        }
        return encrypted.toString();

    }
 
    //Encripta un texto alternando entre dos claves distintas
    public String encriptarDosClaves(String input, int key1, int key2) {

        StringBuilder encrypted = new StringBuilder(input);
        key1 = key1 % 26;
        key2 = key2 % 26;
    
        for (int i = 0; i < encrypted.length(); i++) {
            char ch = encrypted.charAt(i);
            int key = (i % 2 == 0) ? key1 : key2;
    
            if (Character.isLetter(ch)) {
                char newChar = caesarCipher(Character.toString(ch), key).charAt(0);
                encrypted.setCharAt(i, newChar);
            }
        }
        return encrypted.toString();
    }

    public String decryptTwoKeys(String encrypted, int key1, int key2) {
        StringBuilder decrypted = new StringBuilder();

        for (int i = 0; i < encrypted.length(); i++) {
            char c = encrypted.charAt(i);
            if (Character.isLetter(c)) {
                char base = Character.isLowerCase(c) ? 'a' : 'A';
                int key = (i % 2 == 0) ? key1 : key2; // Alterna entre las dos claves
                c = (char) ((c - base - key + 26) % 26 + base);
            }
            decrypted.append(c); // Agrega el carácter descifrado
        }
        return decrypted.toString();
    }

    // -----------------------------------------------------------------------------------------------------------------
    public void testCesar() {
    
        FileResource fr = new FileResource(
                "Test/menssageCrip3.txt");
        String message = fr.asString();

        System.out.print("\n"+encriptarDosClaves(message, 2,20));
    }

    
    public static void main(String[] args) {
        Cesar objCesar = new Cesar();
        objCesar.testCesar();
    }
}
