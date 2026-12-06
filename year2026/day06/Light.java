package year2026.day06;

public class Light {
    private int ID;
    private int numOfConnections;
    private Light[] connections;
    private int[] coords;

    public Light(int number) {
        this.ID = number;
        this.connections = new Light[4];
        this.coords = new int[] { -1, -1 };
    }

    public int getID() {
        return this.ID;
    }

    public int getNumOfConn() {
        return this.numOfConnections;
    }

    public Light[] getConns() {
        return this.connections;
    }

    public int[] getCoords() {
        return this.coords;
    }

    public void addConnections(Light light) {
        this.connections[numOfConnections] = light;
        this.numOfConnections++;
    }

    public void addCords(int x, int y) {
        this.coords[0] = x;
        this.coords[1] = y;
    }

    public String toString() {
        return String.format("Light %d, coords[%d, %d]", this.ID, this.coords[0], this.coords[1]);
    }
}