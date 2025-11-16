package eventpower.model;

public class Connection {

    private String connectionType;
    private String level;
    private float powerKW;
    private String quantity;

    // constructor
    public Connection(String connectionType, String level, float powerKW, String quantity) {

        this.connectionType = connectionType;
        this.level = level;
        this.powerKW = powerKW;

        if(quantity == "null") {
            this.quantity = "1";
        }
        else {
            this.quantity = quantity;
        }
    }

    // getterit
    public String getConnectionType() { return connectionType; }
    public String getLevel() { return level; }
    public float getPowerKW() { return powerKW; }
    public String getQuantity() { return quantity; }

    /*
    @Override
    public String toString() {
        return "ConnectionTypeID=" + connectionTypeID +
               ", LevelID=" + levelID +
               ", Power=" + powerKW + "kW";
    } */
}
