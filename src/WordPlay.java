import java.util.Scanner;

public class WordPlay {
    public static void main(String[] args) {
        
        WordPlay obj = new WordPlay();

       //bj.testIsVowel();
       //obj.testreplaceVowels();
       obj.testEnfatizar();
    }

    public Boolean isVowel(char ch){

        String vocal ="aeiou";
        ch = Character.toLowerCase(ch);
        return vocal.indexOf(ch) != -1;
    }

    // sustituir vocales de frace por ch
    public String replaceVowels(String frase, char ch){

        StringBuilder sb = new StringBuilder(frase);
        String vocales ="aeiou";

        for(int i = 0; i < vocales.length(); i++){
            char vocal = vocales.charAt(i);
            int indice = sb.indexOf(String.valueOf(vocal));

            while (indice != -1){
                sb.setCharAt(indice, ch);
                indice = sb.indexOf(String.valueOf(vocal),indice +1);
            }
        }
        
        return sb.toString();
    }

    public String enfatizar(String frase, char ch){

        StringBuilder sb = new StringBuilder(frase);
        
        for(int i = 0; i < sb.length(); i++){
            char caracterActual = sb.charAt(i);
            if(Character.toLowerCase(caracterActual) == Character.toLowerCase(ch)){

                int indiceactual = i + 1;

                if(indiceactual % 2 == 0){
                    sb.setCharAt(i, '+');
                }else{
                    sb.setCharAt(i, '*');
                }

            }    
        }
        return sb.toString();
    }


    //-----------------------------------------------------------------------------
    public void testIsVowel(){
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Ingrese una letra :");
        char ch = sc.next().charAt(0);
        
        String afirmacion =isVowel(ch) ? "si" : "no";
        
        System.out.print("La letra "+afirmacion+" es una bocal");
    }
    
    public void testreplaceVowels(){
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Ingrese una frase :");
        String frase = sc.nextLine();
        System.out.print("Ingrese un Simbolo para remplasar vocales :");
        char ch = sc.next().charAt(0);
        
        System.out.print(replaceVowels(frase, ch));
    }
    
    public void testEnfatizar(){
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese una frase :");
        String frase = sc.nextLine();
        System.out.print("Ingrese la letra que desea renplazar :");
        char ch = sc.next().charAt(0);
        
        System.out.print(enfatizar(frase, ch));
        
        
    }
}














        


    
    
