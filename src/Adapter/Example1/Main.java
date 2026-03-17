package Adapter.Example1;

public class Main {
    public static void main(String[] args) {
            XmlParser xmlParser = new XmlParser();
            xmlParser.parseXml("ömer");
            DataParser dataParser = new AdapterParse(xmlParser);
            dataParser.parse("ömer");


    }
}
