import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class DayThree {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner scanner = new Scanner(new FileReader("input3.txt"));

        ArrayList<List<String>> map = new ArrayList<List<String>>();

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();

            List<String> item = Arrays.asList(line.split(""));

            map.add(item);
        }

        firstPart(map);
        secondPart(map);
    }

    public static void firstPart(ArrayList<List<String>> map) {
        int sum = 0;
        // Get the numbers and add them together for now
        String possNum = "";
        boolean isPart = false;
        for (int i = 0; i < map.size(); i++) {
            for (int j = 0; j < map.get(i).size(); j++) {
                if (Character.isDigit(map.get(i).get(j).charAt(0)) && j != map.get(i).size() - 1) {
                    possNum += map.get(i).get(j);
                } else if (possNum != "") {

                    if (i != 0 && i != map.size() - 1) {
                        if (!(j - possNum.length() == 0)) {
                            // Check the left side, up, down, and left, and diagonal
                            if (!map.get(i - 1).get(j - possNum.length()).equals(".")
                                    || !map.get(i + 1).get(j - possNum.length()).equals(".")
                                    || !map.get(i).get(j - possNum.length() - 1).equals(".")
                                    || !map.get(i - 1).get(j - possNum.length() - 1).equals(".")
                                    || !map.get(i + 1).get(j - possNum.length() - 1).equals(".")) {
                                isPart = true;
                            }
                        } else {
                            // Check above and below
                            if (!map.get(i - 1).get(j - possNum.length()).equals(".")
                                    || !map.get(i + 1).get(j - possNum.length()).equals(".")) {
                                isPart = true;
                            }
                        }
                        for (int x = j - possNum.length() + 1; x < j - 1; x++) {
                            // Check above and below
                            if (!map.get(i - 1).get(x).equals(".") || !map.get(i + 1).get(x).equals(".")) {
                                isPart = true;
                            }
                        }
                        if (!(j == map.get(i).size() - 1)) {
                            // Check the right side, up, down, and right, and diagonal
                            if (!map.get(i - 1).get(j - 1).equals(".")
                                    || !map.get(i + 1).get(j - 1).equals(".")
                                    || !map.get(i).get(j).equals(".")
                                    || !map.get(i - 1).get(j).equals(".")
                                    || !map.get(i + 1).get(j).equals(".")) {
                                isPart = true;
                            }
                        } else {
                            if (!map.get(i).get(j).equals("."))
                                possNum += map.get(i).get(j);
                            // number = Integer.parseInt(possNum);
                            // Check above and below
                            if (!map.get(i - 1).get(j - 1).equals(".") || !map.get(i + 1).get(j - 1).equals(".")) {
                                isPart = true;
                            }
                        }

                    }

                    // For the first row case
                    if (i == 0) {
                        if (!(j - possNum.length() == 0)) {
                            // Check the left side, down, and left, and diagonal
                            if (!map.get(i + 1).get(j - possNum.length()).equals(".")
                                    || !map.get(i).get(j - possNum.length() - 1).equals(".")
                                    || !map.get(i + 1).get(j - possNum.length() - 1).equals(".")) {
                                isPart = true;
                            }
                        } else {
                            // Check below
                            if (!map.get(i + 1).get(j - possNum.length()).equals(".")) {
                                isPart = true;
                            }
                        }
                        for (int x = j - possNum.length() + 1; x < j - 1; x++) {
                            // Check below
                            if (!map.get(i + 1).get(x).equals(".")) {
                                isPart = true;
                            }
                        }
                        if (!(j == map.get(i).size() - 1)) {
                            // Check the right side, down, and right, and diagonal
                            if (!map.get(i + 1).get(j - 1).equals(".")
                                    || !map.get(i).get(j).equals(".")
                                    || !map.get(i + 1).get(j).equals(".")) {
                                isPart = true;
                            }
                        } else {
                            possNum += map.get(i).get(j);
                            // Check below
                            if (!map.get(i + 1).get(j - 1).equals(".")) {
                                isPart = true;
                            }
                        }

                    }

                    // For the bottom row case
                    if (i == map.size() - 1) {
                        if (!(j - possNum.length() == 0)) {
                            // Check the left side, up, and left, and diagonal
                            if (!map.get(i - 1).get(j - possNum.length()).equals(".")
                                    || !map.get(i).get(j - possNum.length() - 1).equals(".")
                                    || !map.get(i - 1).get(j - possNum.length() - 1).equals(".")) {
                                isPart = true;
                            }
                        } else {
                            // Check above
                            if (!map.get(i - 1).get(j - possNum.length()).equals(".")) {
                                isPart = true;
                            }
                        }
                        for (int x = j - possNum.length() + 1; x < j - 1; x++) {
                            // Check above
                            if (!map.get(i - 1).get(x).equals(".")) {
                                isPart = true;
                            }
                        }
                        if (!(j == map.get(i).size() - 1)) {
                            // Check the right side, up, and right, and diagonal
                            if (!map.get(i - 1).get(j - 1).equals(".")
                                    || !map.get(i).get(j).equals(".")
                                    || !map.get(i - 1).get(j).equals(".")) {
                                isPart = true;
                            }
                        } else {
                            possNum += map.get(i).get(j);
                            // number = Integer.parseInt(possNum);
                            // Check above
                            if (!map.get(i - 1).get(j - 1).equals(".")) {
                                isPart = true;
                            }
                        }
                    }
                    int number = Integer.parseInt(possNum);
                    if (isPart)
                        sum += number;
                    possNum = "";
                    isPart = false;
                }
            }
        }
        System.out.println("The Sum: " + sum);
    }

    public static void secondPart(ArrayList<List<String>> map) {
        for (int i = 0; i < map.size(); i++) {
            for (int j = 0; j < map.get(i).size(); j++) {
                // Check if it's a valid gear
                if (map.get(i).get(j).equals("*")) {
                    // Check up, down, and left, right and diagonal
                }
            }
        }
    }
}
