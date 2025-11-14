package eventpower;

public class Connection {
    private String connectionType;
    private String levelID;
    private float powerKW;
    private String Quantity;

    // rakentaja
    public Connection(int connectionTypeID, int levelID, float powerKW, String Quantity) {
        //ID CONVERSION HERE
        //this.connectionType = connectionTypeID;
        //this.levelID = levelID;
        this.powerKW = powerKW;
        this.Quantity = Quantity;
    }

    // getterit
    public String getConnectionType() { return connectionType; }
    public String getLevelID() { return levelID; }
    public float getPowerKW() { return powerKW; }
    public String getQuantity() { return Quantity; }

    /* 
    @Override
    public String toString() {
        return "ConnectionTypeID=" + connectionTypeID +
               ", LevelID=" + levelID +
               ", Power=" + powerKW + "kW";
    } */
}
