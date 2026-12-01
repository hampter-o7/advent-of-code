package year2016.day17;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

import helperFunctions.HelperFunctions;

public class Part2 {

    public Part2() throws FileNotFoundException {
        File inputPath = new File(System.getProperty("user.dir"), "input.txt");
        Scanner myReader = new Scanner(inputPath);
        System.out.println(shortestPathOut(myReader.nextLine()));
        myReader.close();
    }

    private static int shortestPathOut(String passcode) {
        int longestPath = 0;
        Queue<String> queue = new LinkedList<>();
        queue.add(passcode);
        while (!queue.isEmpty()) {
            String currentPasscode = queue.poll();
            long countUD = currentPasscode.toString().chars().filter(c -> c == 'D').count()
                    - currentPasscode.toString().chars().filter(c -> c == 'U').count();
            long countLR = currentPasscode.toString().chars().filter(c -> c == 'R').count()
                    - currentPasscode.toString().chars().filter(c -> c == 'L').count();
            if (countLR == 3 && countUD == 3) {
                longestPath = Math.max(longestPath, currentPasscode.substring(passcode.length()).length());
                continue;
            }
            String openDoors = HelperFunctions.calculateMD5Hash(currentPasscode);
            for (int i = 0; i < 4; i++) {
                if (openDoors.charAt(i) - 'b' >= 0) {
                    if ((i == 0 || i == 1) && (countUD < 0 || countUD > 3)
                            || (i == 2 || i == 3) && (countLR < 0 || countLR > 3)) {
                        continue;
                    }
                    queue.add(currentPasscode + (i == 0 ? 'U' : i == 1 ? 'D' : i == 2 ? 'L' : 'R'));
                }
            }
        }
        return longestPath;
    }
}