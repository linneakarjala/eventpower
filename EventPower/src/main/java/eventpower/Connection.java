package eventpower;

public class Connection {
    private int connectionTypeID;
    private int levelID;
    private float powerKW;

    public Connection(int connectionTypeID, int levelID, float powerKW) {
        this.connectionTypeID = connectionTypeID;
        this.levelID = levelID;
        this.powerKW = powerKW;
    }

    // getterit
    public int getConnectionTypeID() { return connectionTypeID; }
    public int getLevelID() { return levelID; }
    public float getPowerKW() { return powerKW; }

    @Override
    public String toString() {
        return "ConnectionTypeID=" + connectionTypeID +
               ", LevelID=" + levelID +
               ", Power=" + powerKW + "kW";
    }
}
