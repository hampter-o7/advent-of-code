package year2016.day19;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Part1 {

    public Part1() throws FileNotFoundException {
        File inputPath = new File(System.getProperty("user.dir"), "input.txt");
        Scanner myReader = new Scanner(inputPath);
        System.out.println(calculateWinner(myReader.nextInt()));
        myReader.close();
    }

    private static int calculateWinner(int numElves) {
        ArrayList<Integer> elves = new ArrayList<>();
        for (int i = 1; i < numElves + 1; i++) {
            elves.add(i);
        }
        int i = 1;
        Set<Integer> remove = new HashSet<>();
        while (elves.size() != 1) {
            remove.add(elves.get(i));
            i += 2;
            if (i >= elves.size()) {
                i = i % (elves.size());
                elves.removeAll(remove);
                remove.clear();
            }
        }
        return elves.getFirst();
    }
}