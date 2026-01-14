package parser;

public class JsonParser implements parserInterface{

    public JsonParser(String document){
        parsing(document);
    }

    public void parsing(String document){
        // Actual parsing happens here
        System.out.println("Your json document has been parsed");
    }
}
