import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;
import java.util.Scanner;

public class Pontszamok {

    public static List<Integer> beolvas(String fajlNev)  {
        List<Integer> lista = new ArrayList<>();
        File file = new File(fajlNev);

        try(Scanner sc = new Scanner(file)) {
            sc.nextLine();
            while (sc.hasNextLine()) {
                String sor = sc.nextLine();
                String adat[] = sor.split(" ");
                int szam = Integer.parseInt(adat[1]);
                lista.add(szam);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return lista;
    }

    public static int legnagyobb(){
       int i = 0;

    }

    public static int legkisebb(){

    }

    public static Map<String, Integer> osztalyokLetszama(){

    }

    public static Set<String> kulonbozoOsztalyok(){

    }

    public static List<Integer> duplaz(){

    }
}
