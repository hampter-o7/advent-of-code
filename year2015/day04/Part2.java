package year2015.day04;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.UnsupportedEncodingException;
import java.security.NoSuchAlgorithmException;
import java.util.Scanner;

import helperFunctions.HelperFunctions;

public class Part2 {
    public Part2() throws FileNotFoundException, NoSuchAlgorithmException, UnsupportedEncodingException {
        File inputPath = new File(System.getProperty("user.dir"), "input.txt");
        Scanner myReader = new Scanner(inputPath);
        String key = myReader.nextLine();
        int i = 0;
        String hashText = "";
        while (32 - hashText.length() != 6) {
            i++;
            hashText = HelperFunctions.calculateMD5Hash(key + "" + i).replaceFirst("^0+", "");
        }
        System.out.println(i);
        myReader.close();
    }
}
