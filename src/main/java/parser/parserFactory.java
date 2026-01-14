package parser;

public class parserFactory {

    public parserInterface getParser(String document){
        return switch (document){
            case "csv" -> new csvParser();
            case "json" -> new jsonParser();
            case "pdf" -> new pdfParser();
            case "xml" -> new xmlParser();
            default ->null;
        };
    }
}
