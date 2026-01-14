package parser;

public class CsvParser implements parserInterface{

    public CsvParser(String document){
        parsing(document);
    }

    public void parsing(String document){
        // Actual parsing happens here
        System.out.println("Your csv document has been parsed");
    }
}
