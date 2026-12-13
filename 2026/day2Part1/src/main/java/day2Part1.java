import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class day2Part1 {
   public void main(String[] args) {
       String program1 = "obbvb";
       String program2 = "roygbv";
       String program3 = "vbgyor";
       String program4 = "vvvvvv";

       String waypoints = "roygbv";

       File myFile = new File("src/main/resources/input.txt");

       System.out.println();
       try (Scanner myScanner = new Scanner(myFile)) {
           String input = myScanner.next();
           System.out.println(input);
       } catch (FileNotFoundException e) {
           System.out.println("An error occurred.");
           e.printStackTrace();
       }

       long distanceSum = 0;
       for (int i = 0; i < program1.length(); i++) {
           char c = program1.charAt(i);
           int instD = 0; // distance for this particular instruction
           
           // todo: calculate distance here

           distanceSum += instD;
       }
       System.out.println(distanceSum);

   }
}
