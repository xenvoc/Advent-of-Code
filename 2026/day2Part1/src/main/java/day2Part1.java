import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashSet;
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
       String program5 = "rybryb";
       String inputProgram = "";

       File myFile = new File("src/main/resources/input.txt");

       System.out.println();
       try (Scanner myScanner = new Scanner(myFile)) {
           String input = myScanner.next();
           inputProgram = input;
           System.out.println(input);
       } catch (FileNotFoundException e) {
           System.out.println("An error occurred.");
           e.printStackTrace();
       }

       /*
       long distanceSum = 0;
       CurrRes Res = new CurrRes(0, 0);
       for (int i = 0; i < inputProgram.length(); i++) {
           char c = inputProgram.charAt(i);
           Res = charsDistance(Res, c);

           distanceSum += Res.instD;
       }
       System.out.println(distanceSum);
        */
       // part 2 plan
       long dist_sum = 0;
       String currProgram = program5;

       // Res changes:
       // wayPos is set oustide while;
       // wayPos and instD changed (advancing) after each for cycle;
       // test Res copy iRes used during for cycle to prevent change in the original
       // instD nulled before for, set to currMax during
       CurrRes Res = new CurrRes(0, 0);
       while (!currProgram.isEmpty()) {
           String deduplicate = deduplicateString(currProgram);

           int currMax = -1;
           char currLetter = '-';
           Res = new CurrRes(Res.wayPos, 0);
            for (int i = 0; i < deduplicate.length(); i++) {
                char c = deduplicate.charAt(i);

                // measuring distance
                CurrRes iRes = new CurrRes(Res.wayPos, 0);
                iRes = charsDistance(iRes, c);
                int currDist = iRes.instD;

                if (currDist> currMax) {
                    currMax = currDist; currLetter = c;
                }
            }
            Res = charsDistance(Res, currLetter);
            dist_sum += currMax;
            // remove currLetter from currProgram
           currProgram = currProgram.replaceFirst(String.valueOf(currLetter), "");
       }
       System.out.println(dist_sum);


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

   public String deduplicateString(String fstr) {
       HashSet<Character> extant = new HashSet<>();
       StringBuilder r = new StringBuilder();

       for (char c : fstr.toCharArray()) {
           if (!extant.contains(c)) {
               r.append(c);
               extant.add(c);
           }
       }
       return r.toString();
   }
}

/*
part 1:
program1:
16
program2:
11
program3:
30
program4:
35
input:
3529
 */