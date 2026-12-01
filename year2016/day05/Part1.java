package year2016.day05;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.UnsupportedEncodingException;
import java.security.NoSuchAlgorithmException;
import java.util.Scanner;

import helperFunctions.HelperFunctions;

public class Part1 {

    public Part1() throws FileNotFoundException, UnsupportedEncodingException, NoSuchAlgorithmException {
        File inputPath = new File(System.getProperty("user.dir"), "input.txt");
        Scanner myReader = new Scanner(inputPath);
        System.out.println(generatePassword(myReader.nextLine()));
        myReader.close();
    }

    private static String generatePassword(String line) {
        String key = line;
        String password = "";
        int i = 0;
        for (int j = 0; j < 8; j++) {
            String hashText = "";
            while (32 - hashText.length() != 5) {
                i++;
                hashText = HelperFunctions.calculateMD5Hash(key + "" + i).replaceFirst("^0{1,5}", "");
            }
            password += hashText.charAt(0);
        }
        return password;
    }
}