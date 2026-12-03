import java.util.*;
import java.io.*;

public class DayTwo {

  private static String waypoints = "roygbv";

  public static void main(String[] args) {
    File input = new File("input.txt");
    String program = "";

    try (Scanner scanner = new Scanner(input)){
      program = scanner.nextLine();
    } catch(FileNotFoundException e) {
      e.printStackTrace();
    }
    
    System.out.println(partOne(program));
    System.out.println(partTwo(program));
  }

  private static int partOne(String program) {
    int currentIdx = 1;
    int length = 0;

    for(int i = 0; i < program.length(); i++) {
      char color = program.charAt(i);

      int distance = 1;

      while(color != waypoints.charAt(currentIdx)) {
        distance++;
        currentIdx = (currentIdx + 1) % waypoints.length();
      }

      currentIdx = (currentIdx + 1) % waypoints.length();
      length += distance;
    }

    return length;
  }

  private static int partTwo(String program) {
    // Count frequency of each character, then build in rvbgyo, then pass into part one for distance result
    
    Map<Character, Integer> frequency = new HashMap<>();

    for(char c : program.toCharArray()) {
      frequency.put(c, frequency.getOrDefault(c, 0) + 1);
    }

    String uProgram = "";
    String highDistance = new StringBuilder(waypoints.substring(1)).reverse().toString();
    highDistance = waypoints.charAt(0) + highDistance;
    
    for(int i = 0; i < highDistance.length(); i++) {
      char waypoint = highDistance.charAt(i);

      int freq = frequency.getOrDefault(waypoint, 0);

      for(int j = 0; j < freq; j++) {
        uProgram += waypoint;
      }
    }

    return partOne(uProgram);
  }
}
