import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class day2Part1 {
   public record CurrRes(int wayPos, int instD) {}
    String waypoints = "roygbv";

   public void main(String[] args) {
       // current position in waypoint and current char's distance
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
               Res = charsDistance(Res, c, input);

               distanceSum += Res.instD;
           }
           System.out.println(distanceSum);

       } catch (FileNotFoundException e) {
           System.out.println("An error occurred.");
           e.printStackTrace();
       }


   }

   public CurrRes charsDistance(CurrRes fRes, char fc, String finput) {
       int dist = 1;
       int pos = posCycle(fRes.wayPos);

       // test posCycle
       pos = 5;
       pos = posCycle(pos);
       System.out.println(pos);


       // rework to do ... while and do not cycle pos and dist like I do above
       //while (fc != finput.charAt(pos)) {

       //}

       return new CurrRes(pos, dist);
   }

   // icrement pos, if but keep in range
   public int posCycle(int fpos) {
       fpos++;
       if (fpos > waypoints.length() - 1) fpos = 0;
       return fpos;
   }
}

