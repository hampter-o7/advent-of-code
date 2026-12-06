package year2026.day05;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Set;

public class Part2 {

    public Part2() throws FileNotFoundException {
        File inputPath = new File(System.getProperty("user.dir"), "test1.txt");
        Scanner myReader = new Scanner(inputPath);
        int[][] instructions = convertInstructionsIntoIntArray(myReader.nextLine().trim().split(" "));
        System.out.println(sumOfReachableNumbers(instructions));
        myReader.close();
    }

    private static int sumOfReachableNumbers(int[][] instructions) {
        Queue<Integer> queue = new LinkedList<>();
        Set<Integer> possibleNumbers = new HashSet<>();
        queue.add(0);
        while (!queue.isEmpty()) {
            int currentNumber = queue.poll();
            if (!possibleNumbers.contains(currentNumber)) {
                possibleNumbers.add(currentNumber);
            } else {
                continue;
            }
            for (int[] instruction : instructions) {
                int newNumber = currentNumber;
                switch (instruction[0]) {
                    case 0:
                        newNumber = newNumber * 10 + instruction[1];
                        break;
                    case 1:
                        newNumber *= instruction[1];
                        break;
                    case 2:
                        newNumber /= instruction[1];
                        break;
                    case 3:
                        newNumber = Integer
                                .parseInt((newNumber + "").replaceAll(instruction[1] + "", instruction[2] + ""));
                        break;
                    case 4:
                        newNumber = Integer.parseInt(Integer.toOctalString(newNumber));
                        break;
                    case 5:
                        newNumber /= 10;
                        break;
                }
                if (newNumber / 10000 > 0) {
                    continue;
                }
                queue.add(newNumber);
            }
        }
        int sum = 0;
        for (int number : possibleNumbers) {
            sum += number;
        }
        return sum;
    }

    private static int[][] convertInstructionsIntoIntArray(String[] instructions) {
        int[][] newInstructions = new int[instructions.length][3];
        for (int i = 0; i < instructions.length; i++) {
            if (instructions[i].matches("\\[\\d+\\]")) {
                newInstructions[i][0] = 0;
                newInstructions[i][1] = Integer.parseInt(instructions[i].substring(1, instructions[i].length() - 1));
            } else if (instructions[i].matches("\\[\\*\\d+\\]")) {
                newInstructions[i][0] = 1;
                newInstructions[i][1] = Integer.parseInt(instructions[i].substring(2, instructions[i].length() - 1));
            } else if (instructions[i].matches("\\[/\\d+\\]")) {
                newInstructions[i][0] = 2;
                newInstructions[i][1] = Integer.parseInt(instructions[i].substring(2, instructions[i].length() - 1));
            } else if (instructions[i].matches("\\[\\d+->\\d+\\]")) {
                newInstructions[i][0] = 3;
                String[] numbers = instructions[i].substring(1, instructions[i].length() - 1).split("->");
                newInstructions[i][1] = Integer.parseInt(numbers[0]);
                newInstructions[i][2] = Integer.parseInt(numbers[1]);
            } else if (instructions[i].matches("\\[oct\\]")) {
                newInstructions[i][0] = 4;
            } else if (instructions[i].matches("\\[bksp\\]")) {
                newInstructions[i][0] = 5;
            }
        }
        return newInstructions;
    }
}