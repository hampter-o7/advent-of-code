package year2026.day03;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

import helperFunctions.HelperFunctions;

public class Part1 {

    public Part1() throws FileNotFoundException {
        File inputPath = new File(System.getProperty("user.dir"), "input.txt");
        Scanner myReader = new Scanner(inputPath);
        ArrayList<String> map = new ArrayList<>();
        while (myReader.hasNextLine()) {
            map.add(myReader.nextLine());
        }
        System.out.println(calculateNumOfSquares(HelperFunctions.changeArrayListToBoolArray(map, '#')));
        myReader.close();
    }

    private static int calculateNumOfSquares(boolean[][] forest) {
        int smallerSide = Math.min(forest.length, forest[0].length);
        int counter = 0;
        for (int i = 0; i < forest.length - 1; i++) {
            for (int j = 0; j < forest[0].length - 1; j++) {
                if (forest[i][j]) {
                    for (int k = 1; k < smallerSide - Math.max(i, j); k++) {
                        if (forest[i + k][j] && forest[i][j + k] && forest[i + k][j + k]) {
                            counter++;
                        }
                    }
                }
            }
        }
        return counter;
    }
}