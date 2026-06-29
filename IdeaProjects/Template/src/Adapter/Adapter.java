package Adapter;

public class Adapter implements JsonInterface {

    private String convertedData;

    public Adapter(XmlDataProcessor xml) {
        // Konverzió elkészítése...
        this.convertedData = "{\"key\": \"value\"}";
    }

    @Override
    public void processJsonData() {
        System.out.println(this.convertedData);
    }

    @Override
    public String getJsonData() {
        return this.convertedData;
    }
}
