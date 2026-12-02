package year2026.day02;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Part1 {

    public Part1() throws FileNotFoundException {
        File inputPath = new File(System.getProperty("user.dir"), "input.txt");
        Scanner myReader = new Scanner(inputPath);
        System.out.println(calculateRobotSteps(myReader.nextLine()));
        myReader.close();
    }

    private static int calculateRobotSteps(String robotInstructions) {
        String defaultPath = "roygbvroygbv";
        int prevPosition = 0;
        int robotPathLength = 0;
        for (int i = 0; i < robotInstructions.length(); i++) {
            robotPathLength += defaultPath.substring(prevPosition + 1).indexOf(robotInstructions.charAt(i)) + 1;
            prevPosition = defaultPath.indexOf(robotInstructions.charAt(i));
        }
        return robotPathLength;
    }
}