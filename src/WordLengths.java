
import edu.duke.FileResource;

public class WordLengths {

    public void countWordLengths(FileResource resource, int[] counts) {

        for (String word : resource.words()) {

            int cont = 0;
            int longArray = counts.length;

            for (int k = 0; k < word.length(); k++) {

                char ch = word.charAt(k);
                cont += Character.isLetter(ch) ? 1 : 0;
            }
            if (cont < longArray) {
                counts[cont]++;
            } else {
                counts[30]++;
            }
        }

    }

    public int indexOfMax(int[] values) {
        int maxIndex = 0; // Suponemos que el primer índice es el máximo

        for (int i = 1; i < values.length; i++) {

            if (values[i] > values[maxIndex]) {
                maxIndex = i; // Actualizamos el índice del máximo
            }

        }
        return maxIndex; // Devolvemos el índice del mayor valor
    }

    // --------------------------------------------------------------------------------------------------------------------------------------------------

    public void testCountWordLengths() {
        FileResource resource = new FileResource(
                "C:\\Users\\nathaniel\\OneDrive\\Documentos\\JAVA\\UNVofCalifornia\\CifradoCesar\\Test\\menssageCIPHER.txt");
        int[] counts = new int[31];
        countWordLengths(resource, counts);

        int cont = 0;
        for (int i = 0; i < counts.length; i++) {

            if (counts[i] > 0) {
                System.out.println(counts[i] + " palabras con longitud " + i);
            }
        }
        int workRepet = indexOfMax(counts);
        System.out.println("La palabra que mas se repite en el texo se repite " + workRepet + " veses.");
    }

    public static void main(String[] args) {
        WordLengths objWord = new WordLengths();
        objWord.testCountWordLengths();
    }
}
