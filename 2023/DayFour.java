import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class DayFour {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner scanner = new Scanner(new FileReader("sample.txt"));

        int totalSum = 0;
        List<Integer> cards = new ArrayList<Integer>();
        List<String> lines = new ArrayList<String>();
        int cardNum = 1;
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            cards.add(1);
            lines.add(line);

            totalSum += (int) Math.pow(2, firstPart(line) - 1);

        }
        for (int i = 0; i < cards.size(); i++) {
            secondPart(lines.get(i), cardNum, cards);
            cardNum++;
        }

        for (int i = 0; i < cards.size(); i++) {
            System.out.println(cards.get(i));
        }
        System.out.println(totalSum);
    }

    public static int firstPart(String line) {
        String[] temp = line.split(":");

        String[] numbers = temp[1].split(" ");

        Map<Integer, Integer> winningNumbers = new HashMap<Integer, Integer>();
        boolean hitStopper = false;
        int counter = 0;
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i].equals(""))
                continue;
            if (Character.isDigit(numbers[i].charAt(0))) {
                if (!hitStopper) {
                    winningNumbers.put(Integer.parseInt(numbers[i]), 1);
                } else if (winningNumbers.containsKey(Integer.parseInt(numbers[i]))) {
                    counter++;
                }

            } else {
                hitStopper = true;
            }
        }

        return counter;
    }

    public static int secondPart(String line, int cardNum, List<Integer> cards) {
        int matches = firstPart(line);
        System.out.println(line);
        for (int i = cardNum; i <= matches; i++) {
            cards.set(i, cards.get(i) + 1);
        }
        return matches;
    }
}
