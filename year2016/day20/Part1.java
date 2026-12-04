package year2016.day20;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Part1 {

    public Part1() throws FileNotFoundException {
        File inputPath = new File(System.getProperty("user.dir"), "input.txt");
        Scanner myReader = new Scanner(inputPath);
        ArrayList<long[]> ranges = new ArrayList<>();
        while (myReader.hasNextLine()) {
            String[] rangeString = myReader.nextLine().split("-");
            ranges.add(new long[] { Long.parseLong(rangeString[0]), Long.parseLong(rangeString[1]) });
        }
        System.out.println(lowestWhiteListedIP(ranges));
        myReader.close();
    }

    private static long lowestWhiteListedIP(ArrayList<long[]> ranges) {
        ranges.sort((a, b) -> Long.compare(a[0], b[0]));
        long[] combinedRange = new long[2];
        for (long[] range : ranges) {
            if (range[0] >= combinedRange[0] && range[0] - 1 <= combinedRange[1] && range[1] > combinedRange[1]) {
                combinedRange[1] = range[1];
            }
            if (range[0] > combinedRange[1]) {
                return combinedRange[1] + 1;
            }
        }
        return -1;
    }
}