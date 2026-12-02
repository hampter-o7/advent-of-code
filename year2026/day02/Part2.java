package year2026.day02;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Part2 {

    public Part2() throws FileNotFoundException {
        File inputPath = new File(System.getProperty("user.dir"), "input.txt");
        Scanner myReader = new Scanner(inputPath);
        System.out.println(calculateMaxRobotSteps(myReader.nextLine()));
        myReader.close();
    }

    private static int calculateMaxRobotSteps(String robotInstructions) {
        int robotPathLength = 0;
        int[] robotInsSorted = new int[6];
        for (int i = 0; i < robotInstructions.length(); i++) {
            switch (robotInstructions.charAt(i)) {
                case 'o':
                    robotInsSorted[0]++;
                    break;
                case 'y':
                    robotInsSorted[1]++;
                    break;
                case 'g':
                    robotInsSorted[2]++;
                    break;
                case 'b':
                    robotInsSorted[3]++;
                    break;
                case 'v':
                    robotInsSorted[4]++;
                    break;
                case 'r':
                    robotInsSorted[5]++;
                    break;
            }
        }
        int prevPos = 5;
        for (int i = robotInsSorted.length - 1; i >= 0; i--) {
            if (robotInsSorted[i] == 0) {
                continue;
            }
            robotPathLength += 6 + i - prevPos + (robotInsSorted[i] - 1) * 6;
            prevPos = i;
        }
        return robotPathLength;
    }
}