package Adapter;

public class JsonDataProcessor implements JsonInterface{

    private String jsonData;

    public JsonDataProcessor(String jsonData) {
        this.jsonData = jsonData;
    }

    @Override
    public void processJsonData() {
        System.out.println(jsonData);
    }

    @Override
    public String getJsonData() {
        return this.jsonData;
    }
}
