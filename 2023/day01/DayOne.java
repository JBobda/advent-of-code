import java.util.Scanner;
import java.io.FileNotFoundException;
import java.io.FileReader;

class DayOne {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner scanner = new Scanner(new FileReader("input.txt"));

        int firstTotal = 0;
        int secondTotal = 0;
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            int lineNumber = firstPart(line);
            int secondNumber = secondPart(line);

            firstTotal += lineNumber;
            secondTotal += secondNumber;

        }

        System.out.println("First Total: " + firstTotal);
        System.out.println("Second Total: " + secondTotal);
    }

    public static int firstPart(String line) {
        boolean firstFound = false;
        char first = ' ';
        boolean secondFound = false;
        char second = ' ';
        for (int i = 0; i < line.length(); i++) {
            if (!firstFound && Character.isDigit(line.charAt(i))) {
                first = line.charAt(i);
                firstFound = true;
            }

            if (!secondFound && Character.isDigit(line.charAt(line.length() - i - 1))) {
                second = line.charAt(line.length() - i - 1);
                secondFound = true;
            }
        }
        int lineNumber = Integer.parseInt(first + "" + second);
        return lineNumber;
    }

    public static int secondPart(String line) {
        String update = line;
        String[] search = new String[] { "oneight", "twone", "eightwo", "one", "two", "three", "four", "five",
                "six", "seven", "eight", "nine" };
        String[] replacement = new String[] { "18", "21", "82", "1", "2", "3", "4", "5", "6", "7", "8", "9" };
        for (int i = 0; i < search.length; i++) {
            update = update.replaceAll(search[i], replacement[i]);
        }

        return firstPart(update);
    }
}