package eventpower.entity;

public class Connection {

    private String connectionType;
    private String level;
    private float powerKW;
    private String quantity;

    // default constructor (optional but recommended)
    public Connection() {
    }

    // constructor
    public Connection(String connectionType, String level, float powerKW, String quantity) {

        this.connectionType = connectionType;
        this.level = level;
        this.powerKW = powerKW;

        if ("null".equals(quantity)) {
            this.quantity = "1";
        } else {
            this.quantity = quantity;
        }
    }

    // getterit
    public String getConnectionType() { return connectionType; }
    public String getLevel() { return level; }
    public float getPowerKW() { return powerKW; }
    public String getQuantity() { return quantity; }
}
