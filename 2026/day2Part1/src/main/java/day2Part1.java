import java.io.FileNotFoundException;

public class day2Part1 {
   public void main(String[] args) {
       String program1 = "obbvb";
       String program2 = "roygbv";
       String program3 = "vbgyor";
       String program4 = "vvvvvv";

       File myFile = new File("src/main/resources/example.txt");

       System.out.println();
       try (Scanner myScanner = new Scanner(File)) {
           while (myScanner.hasNextChar()) {
               char c = myScanner.nextChar();
               System.out.print(c);
           } catch (FileNotFoundException e) {
               System.out.println("An error occurred.");
               e.printStackTrace();
           }
           System.out.println();
       }
   }
}
