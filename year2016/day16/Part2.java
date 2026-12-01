package year2016.day16;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Part2 {

    public Part2() throws FileNotFoundException {
        File inputPath = new File(System.getProperty("user.dir"), "input.txt");
        Scanner myReader = new Scanner(inputPath);
        System.out.println(generateChecksum(myReader.nextLine(), 35651584));
        myReader.close();
    }

    private static String generateChecksum(String initialState, int length) {
        StringBuilder newData = new StringBuilder(initialState);
        StringBuilder checksum = new StringBuilder(length);
        int pointer = 0;
        int reversePointer = -1;
        while (newData.length() < length) {
            if (initialState.length() <= pointer) {
                newData.append(reversePointer == -1 || newData.charAt(reversePointer) == '1' ? '0' : '1');
                reversePointer = reversePointer == -1 ? pointer - 1 : reversePointer - 1;
            }
            if (pointer % 2 == 1) {
                checksum.append(newData.charAt(pointer) == newData.charAt(pointer - 1) ? '1' : '0');
            }
            pointer++;
        }
        while (checksum.length() % 2 == 0) {
            StringBuilder newCheckSum = new StringBuilder(checksum.length() / 2);
            for (int i = 1; i < checksum.length(); i += 2) {
                newCheckSum.append((checksum.charAt(i) == checksum.charAt(i - 1) ? '1' : '0'));
            }
            checksum.setLength(0);
            checksum.append(newCheckSum);
        }
        return checksum.toString();
    }
}