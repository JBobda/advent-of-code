import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class DayTwo {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner scanner = new Scanner(new FileReader("input2.txt"));

        int redCheck = 12;
        int greenCheck = 13;
        int blueCheck = 14;

        int gameIdTotal = 0;
        int gamePowerTotal = 0;

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();

            int gameId = firstPart(line, redCheck, greenCheck, blueCheck);
            int gamePower = secondPart(line);

            gameIdTotal += gameId;
            gamePowerTotal += gamePower;
        }

        System.out.println("Game ID Total: " + gameIdTotal);
        System.out.println("Game Power Total: " + gamePowerTotal);

    }

    public static int firstPart(String line, int redCheck, int greenCheck, int blueCheck) {
        String[] dataArr = line.split("[:;,]");
        boolean possibleGame = true;
        for (int i = 0; i < dataArr.length; i++) {
            if (dataArr[i].contains("red")) {
                String numberOnly = dataArr[i].replaceAll("[^0-9]", "");
                int count = Integer.parseInt(numberOnly);
                if (count > redCheck) {
                    possibleGame = false;
                }
            } else if (dataArr[i].contains("green")) {
                String numberOnly = dataArr[i].replaceAll("[^0-9]", "");
                int count = Integer.parseInt(numberOnly);
                if (count > greenCheck) {
                    possibleGame = false;
                }
            } else if (dataArr[i].contains("blue")) {
                String numberOnly = dataArr[i].replaceAll("[^0-9]", "");
                int count = Integer.parseInt(numberOnly);
                if (count > blueCheck) {
                    possibleGame = false;
                }
            }
        }

        if (possibleGame) {
            String numberOnly = dataArr[0].replaceAll("[^0-9]", "");
            int gameId = Integer.parseInt(numberOnly);
            return gameId;
        }

        return 0;
    }

    public static int secondPart(String line) {
        String[] dataArr = line.split("[:;,]");
        Map<String, Integer> minReqs = new HashMap<String, Integer>();
        int gamePower;
        for (int i = 0; i < dataArr.length; i++) {
            if (dataArr[i].contains("red")) {
                String numberOnly = dataArr[i].replaceAll("[^0-9]", "");
                int count = Integer.parseInt(numberOnly);
                if (minReqs.containsKey("red")) {
                    if (minReqs.get("red") < count)
                        minReqs.put("red", count);
                } else {
                    minReqs.put("red", count);
                }
            } else if (dataArr[i].contains("green")) {
                String numberOnly = dataArr[i].replaceAll("[^0-9]", "");
                int count = Integer.parseInt(numberOnly);
                if (minReqs.containsKey("green")) {
                    if (minReqs.get("green") < count)
                        minReqs.put("green", count);
                } else {
                    minReqs.put("green", count);
                }
            } else if (dataArr[i].contains("blue")) {
                String numberOnly = dataArr[i].replaceAll("[^0-9]", "");
                int count = Integer.parseInt(numberOnly);
                if (minReqs.containsKey("blue")) {
                    if (minReqs.get("blue") < count)
                        minReqs.put("blue", count);
                } else {
                    minReqs.put("blue", count);
                }
            }
        }

        gamePower = minReqs.get("red") * minReqs.get("green") * minReqs.get("blue");

        return gamePower;
    }
}
