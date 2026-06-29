import Adapter.Adapter;
import Adapter.JsonDataProcessor;
import Adapter.JsonInterface;
import Adapter.XmlDataProcessor;
import Proxy.ExpensiveObject;
import Proxy.Proxy;
import TemplateMethod.Coffee;
import TemplateMethod.Tea;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Template Method
        Tea tea = new Tea();
        Coffee coffee = new Coffee();

        tea.prepareHotBeverage();
        coffee.prepareHotBeverage();


        // Adapter
        JsonDataProcessor data1 = new JsonDataProcessor("...json");
        JsonDataProcessor data2 = new JsonDataProcessor("...json2");

        List<JsonInterface> jsonDataList = new ArrayList<>();
        jsonDataList.add(data1);
        jsonDataList.add(data2);

        XmlDataProcessor xml = new XmlDataProcessor("...xml");
        xml.processXmlData();

        JsonInterface data3 = new Adapter(xml);
        jsonDataList.add(data3);

        for(JsonInterface ji : jsonDataList) {
            ji.processJsonData();
        }



        // Proxy
        ExpensiveObject object = new Proxy();
        object.process();

    }
}