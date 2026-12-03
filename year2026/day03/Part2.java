package year2026.day03;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

import helperFunctions.HelperFunctions;

public class Part2 {

    public Part2() throws FileNotFoundException {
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
                    for (int k = 1; k < smallerSide - i; k++) {
                        for (int l1 = 1; l1 < k; l1++) {
                            int l2 = k - l1;
                            if (i + k < forest.length && j + l2 < forest[0].length && j - l1 >= 0 &&
                                    forest[i + l1][j + l2] &&
                                    forest[i + l2][j - l1] &&
                                    forest[i + k][j + l2 - l1]) {
                                counter++;
                            }
                        }
                    }
                }
            }
        }
        return counter;
    }
}