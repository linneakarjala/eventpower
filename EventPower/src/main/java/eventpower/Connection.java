package eventpower;

public class Connection {
    private int connectionTypeID;
    private int levelID;
    private int powerKW;

    public Connection(int connectionTypeID, int levelID, int powerKW) {
        this.connectionTypeID = connectionTypeID;
        this.levelID = levelID;
        this.powerKW = powerKW;
    }

    public int getConnectionTypeID() { return connectionTypeID; }
    public int getLevelID() { return levelID; }
    public int getPowerKW() { return powerKW; }

    @Override
    public String toString() {
        return "ConnectionTypeID=" + connectionTypeID +
               ", LevelID=" + levelID +
               ", Power=" + powerKW + "kW";
    }
}
