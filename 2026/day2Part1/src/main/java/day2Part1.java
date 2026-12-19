import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class day2Part1 {
    // current position in waypoint and current char's distance
   public record CurrRes(int wayPos, int instD) {}
    String waypoints = "roygbv";

   public void main(String[] args) {
       String program1 = "obbvb";
       String program2 = "roygbv";
       String program3 = "vbgyor";
       String program4 = "vvvvvv";

       File myFile = new File("src/main/resources/input.txt");

       System.out.println();
       try (Scanner myScanner = new Scanner(myFile)) {
           String input = myScanner.next();
           System.out.println(input);


           long distanceSum = 0;
           CurrRes Res = new CurrRes(0, 0);
           for (int i = 0; i < program1.length(); i++) {
               char c = program1.charAt(i);
               Res = charsDistance(Res, c);

               distanceSum += Res.instD;
           }
           System.out.println(distanceSum);

       } catch (FileNotFoundException e) {
           System.out.println("An error occurred.");
           e.printStackTrace();
       }


   }

   public CurrRes charsDistance(CurrRes fRes, char fc) {
       int dist = 0;
       int pos = fRes.wayPos;


       do {
           dist++;
           pos = posCycle(pos);

       } while (fc != waypoints.charAt(pos));

       return new CurrRes(pos, dist);
   }

   // increment pos, but keep in range
   public int posCycle(int fpos) {
       fpos++;
       if (fpos > waypoints.length() - 1) fpos = 0;
       return fpos;
   }
}

