import java.util.*;
import java.io.*;

public class Solution {
  public static void main(String[] args) {
    File input = new File("input.txt");

    List<List<Character>> grid = new ArrayList<>();
    
    try (Scanner scanner = new Scanner(input)) {
      while(scanner.hasNextLine()) {
        String line = scanner.nextLine();
        
        // Add each character in the line to the grid
        List<Character> row = new ArrayList<>();
        for(char c : line.toCharArray()) {
          row.add(c);
        }

        grid.add(row);
      }
    } catch (FileNotFoundException e) {
      e.printStackTrace();
    }

    System.out.println(grid);
    System.out.println(partOne(grid));
    System.out.println(partTwo(grid));
  }

  private static int partOne(List<List<Character>> grid) {
    // Iterate through the grid and check the square of varying sizes if possible and count
    
    int count = 0;
    
    // Outer most loop is to keep track of the offset amount
    for(int offset = 1; offset < grid.size(); offset++) {
      for(int i = 0; i < grid.size(); i++) {
        for(int j = 0; j < grid.get(i).size(); j++) {
          if(i + offset < grid.size() && j + offset < grid.get(i).size() && grid.get(i).get(j) == '#' && grid.get(i + offset).get(j) == '#' && grid.get(i).get(j + offset) == '#' && grid.get(i + offset).get(j + offset) == '#') {
            count++;
          }
        }
      }
    }

    return count;
  }

