import java.util.*;
import java.io.File;
import java.io.FileNotFoundException;

public class DayOne {

  public static class Container {
    public int id;
    public int count;

    public Container(int id, int count) {
      this.id = id;
      this.count = count;
    }
  }

  public static void main(String[] args) {
    File input = new File("input.txt");

    List<Integer> ids = new ArrayList<>();

    try(Scanner scanner = new Scanner(input)) {
      while(scanner.hasNextInt()) {
        int num = scanner.nextInt();
        ids.add(num);
      }
    } catch(FileNotFoundException e) {
      e.printStackTrace();
    }

    System.out.println("1: " + partOne(ids));
    System.out.println("2: " + partTwo(ids));
  }

  private static long partOne(List<Integer> ids) {
    Map<Integer, Integer> frequency = getFrequency(ids);
    
    // Iterate through again to get most frequent
    PriorityQueue<Container> pq = new PriorityQueue<>((a, b) -> b.count - a.count);

    for(int key : frequency.keySet()) {
      pq.add(new Container(key, frequency.get(key)));
    }

    int result = 1;
    
    for(int i = 0; i < 3; i++) {
      int id = pq.poll().id;
      result *= id; 
    }

    return result;
  }

  private static int partTwo(List<Integer> ids) {
    Map<Integer, Integer> frequency = getFrequency(ids);

    // Iterate through again to get most frequent
    PriorityQueue<Container> pq = new PriorityQueue<>((a, b) -> a.count - b.count);

    for(int key : frequency.keySet()) {
      pq.add(new Container(key, frequency.get(key)));
    }

    int result = 1;
    
    for(int i = 0; i < 3; i++) {
      int id = pq.poll().id;
      result *= id; 
    }

    return result;
  }

  private static Map<Integer, Integer> getFrequency(List<Integer> ids) {
    Map<Integer, Integer> frequency = new HashMap<>();

    for(int i =  0; i < ids.size(); i++) {
      frequency.put(ids.get(i), frequency.getOrDefault(ids.get(i), 0) + 1);
    }

    return frequency;
  }
}
