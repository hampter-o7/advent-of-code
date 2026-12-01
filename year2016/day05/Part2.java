package year2016.day05;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

import helperFunctions.HelperFunctions;

public class Part2 {

    public Part2() throws FileNotFoundException {
        File inputPath = new File(System.getProperty("user.dir"), "input.txt");
        Scanner myReader = new Scanner(inputPath);
        System.out.println(generatePassword(myReader.nextLine()));
        myReader.close();
    }

    private static String generatePassword(String line) {
        String key = line;
        char[] password = new char[8];
        int counter = 0;
        int i = 0;
        while (true) {
            String hashText = "";
            while (32 - hashText.length() != 5) {
                i++;
                hashText = HelperFunctions.calculateMD5Hash(key + "" + i).replaceFirst("^0{1,5}", "");
            }
            if (Character.isDigit(hashText.charAt(0)) && Integer.parseInt(hashText.charAt(0) + "") < 8
                    && password[Integer.parseInt(hashText.charAt(0) + "")] == '\u0000') {
                password[Integer.parseInt(hashText.charAt(0) + "")] = hashText.charAt(1);
                counter++;
                if (counter == password.length) {
                    String output = "";
                    for (int j = 0; j < password.length; j++) {
                        output += password[j];
                    }
                    return output;
                }
            }
            i++;
        }
    }
}