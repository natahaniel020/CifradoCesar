import edu.duke.FileResource;

public class CaesarBreaker {
    // cuenta cuántas veces aparece cada letra del abecedario (A-Z)
    public int[] countLetters(String imput) {

        String abc = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        int[] frecuencia = new int[26];
        String Mimput = imput.toUpperCase().replaceAll("[^A-Z]", "");

        for (int i = 0; i < Mimput.length(); i++) {
            char ch = Mimput.charAt(i);
            int index = abc.indexOf(ch);
            if (index != -1) {
                frecuencia[index] += 1;
            }
        }
        return frecuencia;
    }

    // Devuelve el índice con la letra más frecuente
    public int maxIndex(int[] arr) {
        int maxIndex = 0;

    for (int i = 1; i < arr.length; i++) { // empieza desde 1 porque asumimos que el índice 0 es el inicial
        if (arr[i] > arr[maxIndex]) {
            maxIndex = i;
        }
        // en caso de empate, no hacemos nada: se queda con el primero
    }

    return maxIndex;
    }

    // DIVIDE LA CADENA EN DOS.
    public String halfOfString(String mensaje, int inicio) {

        StringBuilder result = new StringBuilder();
        for (int i = inicio; i < mensaje.length(); i += 2) {
            result.append(mensaje.charAt(i));
        }
        return result.toString();
    
    }

    // CALCULAS LA CLAVE
    public int getKey(String s) {
        int[] freqs = countLetters(s);
        int maxDex = maxIndex(freqs);
        String ALPHABET = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        char[] commonLetters = { 'E', 'E', 'T', 'A', 'O', 'I', 'N', 'S', 'H', 'R', 'L' };

        for (char candidate : commonLetters) {
            int dKey = maxDex - ALPHABET.indexOf(candidate);
            if (dKey < 0) {
                dKey += 26;
            }
            return dKey;
        }
        return maxDex - 4;

    }
    //Calcula la clave del Descifrado.
    public String decrypt(String encrypted) {
        Cesar cc = new Cesar();

        int key = getKey(encrypted);

        String decrypted = cc.caesarCipher(encrypted, 26 - key);

        System.out.println("Clave usada: " + key);
        System.out.println("Mensaje descifrado: " + decrypted);

        return decrypted;
    }

    // -----------------------------------------------------------
    public String decryptTwoKeys(String encrypyed) {

        Cesar cc = new Cesar();

        String oneCadena = halfOfString(encrypyed, 0);
        String twoCadena = halfOfString(encrypyed, 1);

        int key1 = getKey(oneCadena);
        int key2 = getKey(twoCadena);

        System.out.println("\n key1 = " + key1 + " | key2 = " + key2);
        return cc.decryptTwoKeys(encrypyed, key1, key2);
    }

    // -------------------------------------------------------------------------------------------------------------------------------

    public void testDecrypt() {
        FileResource fr = new FileResource(
                "C:\\Users\\nathaniel\\OneDrive\\Documentos\\JAVA\\UNVofCalifornia\\CifradoCesar\\Test\\menssageCIPHER.txt");
        String frase = fr.asString();

        System.out.println("--" + decrypt(frase));
    }

    public void testdecryptTwoKey() {
        FileResource fr = new FileResource(
                "C:\\Users\\nathaniel\\OneDrive\\Documentos\\JAVA\\UNVofCalifornia\\CifradoCesar\\Test\\menssageCrip3.txt");
        String frase = fr.asString();

        System.out.println("\n" + decryptTwoKeys(frase));
    }

    // ---------------------------------------------------------------------------------------------------------------------------------

    public static void main(String[] args) {
        CaesarBreaker objCB = new CaesarBreaker();
        // objCB.testDecrypt();
        objCB.testdecryptTwoKey();
    }
}
