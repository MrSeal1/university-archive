package Adapter;

public class XmlDataProcessor implements XmlInterface{

    private String xmlData;

    public XmlDataProcessor(String xmlData) {
        this.xmlData = xmlData;
    }

    @Override
    public void processXmlData() {
        System.out.println(xmlData);
    }

    @Override
    public String getXmlData() {
        return xmlData;
    }
}
