package year2016.day18;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Part2 {

    public Part2() throws FileNotFoundException {
        File inputPath = new File(System.getProperty("user.dir"), "input.txt");
        Scanner myReader = new Scanner(inputPath);
        System.out.println(calculateNumSafeSpots(myReader.nextLine(), 400000));
        myReader.close();
    }

    private static int calculateNumSafeSpots(String firstLine, int rows) {
        String previousLine = "." + firstLine + ".";
        int counter = firstLine.length() - firstLine.replace(".", "").length();
        for (int j = 0; j < rows - 1; j++) {
            String nextLine = ".";
            for (int i = 1; i < previousLine.length() - 1; i++) {
                nextLine += previousLine.charAt(i - 1) == '^' ^ previousLine.charAt(i + 1) == '^' ? '^' : '.';
            }
            nextLine += ".";
            previousLine = nextLine;
            counter += nextLine.length() - nextLine.replace(".", "").length() - 2;
        }
        return counter;
    }
}