package year2026.day01;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

import helperFunctions.Pair;

public class Part2 {

    public Part2() throws FileNotFoundException {
        File inputPath = new File(System.getProperty("user.dir"), "input.txt");
        Scanner myReader = new Scanner(inputPath);
        HashMap<Integer, Integer> IDs = new HashMap<>();
        while (myReader.hasNextInt()) {
            int newID = myReader.nextInt();
            IDs.put(newID, IDs.getOrDefault(newID, 0) + 1);
        }
        ArrayList<Pair<Integer, Integer>> mostIDs = new ArrayList<>();
        for (int id : IDs.keySet()) {
            int value = IDs.get(id);
            if (mostIDs.isEmpty() || value < mostIDs.getFirst().getRight()) {
                mostIDs.addFirst(new Pair<Integer, Integer>(id, IDs.get(id)));
            } else if (mostIDs.size() == 1 || value < mostIDs.get(1).getRight()) {
                mostIDs.add(1, new Pair<Integer, Integer>(id, IDs.get(id)));
            } else if (mostIDs.size() == 2 || value < mostIDs.get(2).getRight()) {
                mostIDs.add(2, new Pair<Integer, Integer>(id, IDs.get(id)));
            }
        }
        System.out.println(mostIDs.get(0).getLeft() * mostIDs.get(1).getLeft() * mostIDs.get(2).getLeft());
        myReader.close();
    }
}