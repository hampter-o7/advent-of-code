package year2016.day20;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Part2 {

    public Part2() throws FileNotFoundException {
        File inputPath = new File(System.getProperty("user.dir"), "input.txt");
        Scanner myReader = new Scanner(inputPath);
        ArrayList<long[]> ranges = new ArrayList<>();
        while (myReader.hasNextLine()) {
            String[] rangeString = myReader.nextLine().split("-");
            ranges.add(new long[] { Long.parseLong(rangeString[0]), Long.parseLong(rangeString[1]) });
        }
        System.out.println(numWhitelistedIPs(ranges));
        myReader.close();
    }

    private static long numWhitelistedIPs(ArrayList<long[]> ranges) {
        long IPCounter = 0;
        ranges.sort((a, b) -> Long.compare(a[0], b[0]));
        long[] combinedRange = new long[2];
        for (long[] range : ranges) {
            if (range[0] >= combinedRange[0] && range[0] - 1 <= combinedRange[1] && range[1] > combinedRange[1]) {
                combinedRange[1] = range[1];
            } else if (range[0] > combinedRange[1]) {
                IPCounter += range[0] - combinedRange[1] - 1;
                combinedRange[0] = range[0];
                combinedRange[1] = range[1];
            }
        }
        IPCounter += 4294967295L - combinedRange[1];
        return IPCounter;
    }
}