package Adapter.Example1;

public class AdapterParse implements DataParser {


    private  XmlParser xmlParser;

    public AdapterParse(XmlParser xmlParser) {
        this.xmlParser = xmlParser;
    }

    @Override
   public void parse(String data){
            xmlParser.parseXml(data);

    }

}
