package year2026.day06;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Part2 {

    private static int[] COORDINATES_ID_1 = { 47, 30 };
    private static int[] COORDINATES_ID_2 = { 29, 59 };
    private static int[] COORDINATES_ID_3 = { 56, 35 };

    public Part2() throws FileNotFoundException {
        File inputPath = new File(System.getProperty("user.dir"), "input.txt");
        Scanner myReader = new Scanner(inputPath);
        ArrayList<Light> lights = new ArrayList<>();
        while (myReader.hasNextLine()) {
            makeNewConnections(myReader.nextLine(), lights);
        }
        myReader.close();
        int[] coords = findCoordsOf2026(lights);
        System.out.printf("%d,%d", coords[0], coords[1]);
    }

    private static int[] findCoordsOf2026(ArrayList<Light> lights) {
        Light closestCorner = findClosestCorner(2, lights);
        ArrayList<Light> diagonal = findDiagonalFromCorner(closestCorner);
        setCoordsOfDiagonal(diagonal);
        int[] distance = { -1 };
        ArrayList<int[][]> differences = new ArrayList<>();
        Light firstClosestLight = findShortestStraightPathFromDiagonal(diagonal, 1, distance);
        differences.add(calculatePossibleDiff(firstClosestLight, distance[0], COORDINATES_ID_1));
        firstClosestLight = findShortestStraightPathFromDiagonal(diagonal, 2, distance);
        differences.add(calculatePossibleDiff(firstClosestLight, distance[0], COORDINATES_ID_2));
        firstClosestLight = findShortestStraightPathFromDiagonal(diagonal, 3, distance);
        differences.add(calculatePossibleDiff(firstClosestLight, distance[0], COORDINATES_ID_3));
        boolean isSameDiff = true;
        int[] realDiff = null;
        for (int[] difference : differences.get(0)) {
            inner: for (int[][] diffs : differences) {
                for (int[] diff : diffs) {
                    if (difference[0] == diff[0] && difference[1] == diff[1]) {
                        continue inner;
                    }
                }
                isSameDiff = false;
            }
            if (isSameDiff) {
                realDiff = difference;
            }
        }
        firstClosestLight = findShortestStraightPathFromDiagonal(diagonal, 2026, distance);
        if (distance[0] == 0) {
            return new int[] { firstClosestLight.getCoords()[0] + realDiff[0],
                    firstClosestLight.getCoords()[1] + realDiff[1] };
        }
        // TODO add if distance is not 0
        return null;
    }

    private static int[][] calculatePossibleDiff(Light closestLight, int distance, int[] realCoords) {
        int[][] difference = new int[2][2];
        int[] coords = closestLight.getCoords();
        difference[0][0] = realCoords[0] - coords[0];
        difference[0][1] = realCoords[1] - coords[1] + distance;
        difference[1][0] = realCoords[0] - coords[0] - distance;
        difference[1][1] = realCoords[1] - coords[1];
        return difference;
    }

    private static Light findShortestStraightPathFromDiagonal(ArrayList<Light> diagonal, int ID, int[] closest) {
        Light firstClosestLight = null;
        closest[0] = diagonal.size();
        for (Light diagonalLight : diagonal) {
            int distance = findClosestPath(diagonalLight, ID, closest[0] + 1);
            if (distance < closest[0]) {
                firstClosestLight = diagonalLight;
                closest[0] = distance;
            }
        }
        return firstClosestLight;
    }

    private static int findClosestPath(Light light, int ID, int maxSteps) {
        Set<Light> currentLights = new HashSet<>();
        currentLights.add(light);
        Set<Light> prevLights = new HashSet<>();
        Set<Light> nextLights = new HashSet<>();
        int i = 0;
        while (i < maxSteps) {
            for (Light current : currentLights) {
                if (current.getID() == ID) {
                    return i;
                }
                Light[] conns = current.getConns();
                for (int j = 0; j < conns.length; j++) {
                    Light conn = conns[j];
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
            i++;
        }
        return maxSteps;
    }

    private static void setCoordsOfDiagonal(ArrayList<Light> diagonal) {
        for (int i = 0; i < diagonal.size(); i++) {
            diagonal.get(i).addCords(i, diagonal.size() - i - 1);
        }
    }

    private static ArrayList<Light> findDiagonalFromCorner(Light corner) {
        ArrayList<Light> diagonal = new ArrayList<>();
        diagonal.add(corner);
        Set<Light> currentLights = new HashSet<>();
        Set<Light> prevLights = new HashSet<>();
        Set<Light> nextLights = new HashSet<>();
        currentLights.add(corner);
        while (!currentLights.isEmpty()) {
            inner: for (Light light : currentLights) {
                Light[] connections = light.getConns();
                for (int i = 0; i < connections.length; i++) {
                    Light conn = connections[i];
                    if (conn == null) {
                        break;
                    }
                    if (prevLights.contains(conn)) {
                        continue;
                    }
                    if (nextLights.contains(conn)) {
                        diagonal.add(conn);
                        nextLights.clear();
                        nextLights.add(conn);
                        break inner;
                    }
                    nextLights.add(conn);
                }
            }
            prevLights.addAll(currentLights);
            currentLights.clear();
            currentLights.addAll(nextLights);
            nextLights.clear();
        }
        return diagonal;
    }

    private static Light findClosestCorner(int ID, ArrayList<Light> lights) {
        Set<Light> currentLights = new HashSet<>();
        for (Light light : lights) {
            if (light.getID() == ID) {
                currentLights.add(light);
                break;
            }
        }
        Set<Light> prevLights = new HashSet<>();
        Set<Light> nextLights = new HashSet<>();
        Light closestCorner = null;
        int i = 0;
        int[] distanceFromEdge = { -1, -1 };
        outer: while (true) {
            for (Light light : currentLights) {
                int numOfConn = light.getNumOfConn();
                if (numOfConn == 2) {
                    closestCorner = light;
                    distanceFromEdge[1] = i;
                    break outer;
                }
                if (distanceFromEdge[0] == -1 && numOfConn == 3) {
                    distanceFromEdge[0] = i;
                    nextLights.clear();
                    currentLights.clear();
                    prevLights.clear();
                    nextLights.add(light);
                    i = 0;
                    break;
                }
                Light[] connections = light.getConns();
                for (int j = 0; j < connections.length - (numOfConn == 3 ? 1 : 0); j++) {
                    Light conn = connections[j];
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
            i++;
        }
        return closestCorner;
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