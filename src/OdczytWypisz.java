import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

/**
 * 2. 3. Napisz program, który odczyta zawartość pliku "powitanie.txt" i wypisze ją na konsolę.
 */
public class OdczytWypisz {
    public static void main(String[] args) {
        File plik = new File("powitanie.txt");
        try(BufferedReader breader = new BufferedReader(new FileReader(plik))){
            String linia;
            while ((linia = breader.readLine()) != null) {
                System.out.println(linia);
            }
        }catch(IOException e){
                System.err.println("Error: " + e.getMessage());
        }
    }
}
