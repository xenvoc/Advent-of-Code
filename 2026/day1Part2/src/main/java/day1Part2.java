import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;


public class day1Part2 {

    public void main(String[] args) {
          File myFile = new File("src/main/resources/input.txt");
          HashMap<Integer, Integer> map = new HashMap<>();

          try (Scanner myScanner = new Scanner(myFile)) {
              while (myScanner.hasNextInt()) {
                  int next = myScanner.nextInt();
                  //System.out.println(next);
                  map.putIfAbsent(next, 0);
                  map.put(next, map.get(next)+1);
              }
          } catch (FileNotFoundException e) {
              System.out.println("An error occurred.");
              e.printStackTrace();
          }
        System.out.println(map);
          List<Map.Entry<Integer, Integer>> bottom3 = map.entrySet().stream()
                  .sorted(Map.Entry.<Integer, Integer>comparingByValue())
                  .limit(3)
                  .toList();
          long result = 1;
          for (var entry : bottom3) {
              result *= entry.getKey();
              System.out.println(entry.getKey() + " -> " + entry.getValue());
          }
        System.out.println(result);
    }

}

/*
example
57 -> 6
43 -> 5
76 -> 4
186276

input:
506 -> 7
244 -> 6
908 -> 6
112105312

Part2, bottom3 input:
354 -> 1
612 -> 1
658 -> 2
142554384
 */
