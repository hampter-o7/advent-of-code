package year2026.day06;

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
        ArrayList<Light> lights = new ArrayList<>();
        while (myReader.hasNextLine()) {
            makeNewConnections(myReader.nextLine(), lights);
        }
        myReader.close();
        System.out.println(findMiddle(lights));
    }

    private static int findMiddle(ArrayList<Light> lights) {
        Set<Light> currentLights = new HashSet<>();
        for (Light light : lights) {
            if (light.getNumOfConn() == 2) {
                currentLights.add(light);
            }
        }
        Set<Light> prevLights = new HashSet<>();
        Set<Light> nextLights = new HashSet<>();
        while (currentLights.size() != 1) {
            for (Light light : currentLights) {
                Light[] connections = light.getConns();
                for (int i = 0; i < connections.length; i++) {
                    Light conn = connections[i];
                    if (conn == null) {
                        break;
                    }
                    if (prevLights.contains(conn) || nextLights.contains(conn)) {
                        continue;
                    }
                    nextLights.add(conn);
                }
            }
            prevLights.addAll(currentLights);
            currentLights.clear();
            currentLights.addAll(nextLights);
            nextLights.clear();
        }
        return currentLights.iterator().next().getID();
    }

    private static void makeNewConnections(String line, ArrayList<Light> lights) {
        String[] connections1 = line.split("-");
        String[] connections2 = connections1[1].split(",");
        int[] lightIDs = new int[connections2.length + 1];
        lightIDs[0] = Integer.parseInt(connections1[0]);
        for (int i = 0; i < connections2.length; i++) {
            lightIDs[i + 1] = Integer.parseInt(connections2[i]);
        }
        Light[] lightConns = findLights(lightIDs, lights);
        for (int i = 1; i < lightConns.length; i++) {
            lightConns[0].addConnections(lightConns[i]);
            lightConns[i].addConnections(lightConns[0]);
        }
    }

    private static Light[] findLights(int[] lightIDs, ArrayList<Light> lights) {
        Light[] newLights = new Light[lightIDs.length];
        for (Light light : lights) {
            for (int i = 0; i < lightIDs.length; i++) {
                if (newLights[i] == null && lightIDs[i] == light.getID()) {
                    newLights[i] = light;
                }
            }
        }
        for (int i = 0; i < newLights.length; i++) {
            if (newLights[i] == null) {
                newLights[i] = new Light(lightIDs[i]);
                lights.add(newLights[i]);
            }
        }
        return newLights;
    }
}