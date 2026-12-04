package year2026.day04;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Part2 {

    public Part2() throws FileNotFoundException {
        File inputPath = new File(System.getProperty("user.dir"), "input.txt");
        Scanner myReader = new Scanner(inputPath);
        StringBuilder barcode = new StringBuilder();
        while (myReader.hasNextLine()) {
            barcode.append(myReader.nextLine().trim());
        }
        System.out.println(calculateCheapestInstructions(barcode.toString()));
        myReader.close();
    }

    private static int calculateCheapestInstructions(String barcode) {
        Set<Character> allChars = new HashSet<>();
        for (char c : barcode.toCharArray()) {
            allChars.add(c);
        }
        if (allChars.size() == 1 && allChars.iterator().next() == '?') {
            return 1;
        }
        allChars.remove('?');
        ArrayList<Character> options = new ArrayList<>(allChars);
        outer: for (int i = options.size(); i < barcode.length(); i++) {
            String[] split = barcode.split("(?<=\\G" + ".".repeat(i) + ")");
            StringBuilder newInstructions = new StringBuilder(" ".repeat(i));
            for (int j = 0; j < split.length; j++) {
                for (int k = 0; k < split[j].length(); k++) {
                    char currentChar = split[j].charAt(k);
                    if (currentChar == '?') {
                        continue;
                    }
                    if (newInstructions.charAt(k) == ' ') {
                        newInstructions.setCharAt(k, currentChar);
                    } else if (newInstructions.charAt(k) != currentChar) {
                        continue outer;
                    }
                }
            }
            return newInstructions.length();
        }
        return barcode.length();
    }
}