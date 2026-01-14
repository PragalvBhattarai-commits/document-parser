package parser;

public class PdfParser implements parserInterface{

    public PdfParser(String document){
        parsing(document);
    }

    public void parsing(String document){
        // Actual parsing happens here
        System.out.println("Your pdf document has been parsed");
    }
}
