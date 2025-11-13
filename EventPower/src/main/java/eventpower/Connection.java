package eventpower;

public class Connection {
    private String connectionType;
    private String levelID;
    private String powerKW;

    // rakentaja
    public Connection(int connectionTypeID, int levelID, float powerKW) {
        //ID CONVERSION HERE
        this.connectionType = connectionTypeID;
        this.levelID = levelID;
        this.powerKW = powerKW;
    }

    // getterit
    public String getConnectionType() { return connectionType; }
    public String getLevelID() { return levelID; }
    public String getPowerKW() { return powerKW; }

    /* 
    @Override
    public String toString() {
        return "ConnectionTypeID=" + connectionTypeID +
               ", LevelID=" + levelID +
               ", Power=" + powerKW + "kW";
    } */
}
