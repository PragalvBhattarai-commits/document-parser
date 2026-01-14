package parser;

public class XmlParser implements parserInterface{

    public XmlParser(String document){
        parsing(document);
    }

    public void parsing(String document){
        // Actual parsing happens here
        System.out.println("Your xml document has been parsed");
    }
}
