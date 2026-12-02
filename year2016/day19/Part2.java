package year2016.day19;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.LinkedList;
import java.util.Scanner;

public class Part2 {

    public Part2() throws FileNotFoundException {
        File inputPath = new File(System.getProperty("user.dir"), "input.txt");
        Scanner myReader = new Scanner(inputPath);
        System.out.println(calculateWinner(myReader.nextInt()));
        myReader.close();
    }

    private static int calculateWinner(int numElves) {
        LinkedList<Integer> first = new LinkedList<>();
        LinkedList<Integer> second = new LinkedList<>();
        for (int i = 1; i <= numElves; i++) {
            if (i <= numElves / 2) {
                first.addLast(i);
            } else {
                second.addLast(i);
            }
        }
        while (first.size() + second.size() != 1) {
            if (first.size() <= second.size()) {
                second.pollFirst();
            } else {
                first.pollLast();
            }
            second.addLast(first.pollFirst());
            first.addLast(second.pollFirst());
        }
        return first.getFirst();
    }
}