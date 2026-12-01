package helperFunctions;

import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;

public class HelperFunctions {
    public static char[][] changeArrayListToCharArray(ArrayList<String> map) {
        char[][] arrayChar = new char[map.size()][map.get(0).length()];
        for (int i = 0; i < arrayChar.length; i++) {
            arrayChar[i] = map.get(i).toCharArray();
        }
        return arrayChar;
    }

    public static int[][] changeArrayListToIntArray(ArrayList<String> map) {
        int[][] arrayInt = new int[map.size()][map.get(0).length()];
        for (int i = 0; i < arrayInt.length; i++) {
            for (int j = 0; j < arrayInt[i].length; j++) {
                arrayInt[i][j] = map.get(i).charAt(j) - '0';
            }
        }
        return arrayInt;
    }

    public static boolean[][] changeArrayListToBoolArray(ArrayList<String> map, char on) {
        boolean[][] arrayBool = new boolean[map.size()][map.get(0).length()];
        for (int i = 0; i < arrayBool.length; i++) {
            for (int j = 0; j < arrayBool[i].length; j++) {
                arrayBool[i][j] = map.get(i).charAt(j) == on;
            }
        }
        return arrayBool;
    }

    public static String charArrayToString(char[][] array) {
        String string = "";
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                string += array[i][j];
            }
            string += '\n';
        }
        return string;
    }

    public static boolean doesArrayListContainIntArray(ArrayList<int[]> arrayList, int[] array,
            int endElementExcluded) {
        outer: for (int[] array1 : arrayList) {
            for (int i = 0; i < endElementExcluded; i++) {
                if (array1[i] != array[i]) {
                    continue outer;
                }
            }
            return true;
        }
        return false;
    }

    public static void printBoolArray(boolean[][] array) {
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                System.out.print(array[i][j] ? '#' : '.');
            }
            System.out.println();
        }
        System.out.println();
    }

    public static String calculateMD5Hash(String data) {
        try {
            byte[] bytesOfMessage = data.getBytes(StandardCharsets.UTF_8);
            byte[] theMD5digest = MessageDigest.getInstance("MD5").digest(bytesOfMessage);
            BigInteger bigInt = new BigInteger(1, theMD5digest);
            return String.format("%032x", bigInt);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
