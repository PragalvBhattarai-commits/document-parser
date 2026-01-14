package parser;

public class ParserFactory {

    public parserInterface getParser(String filePath, String fileName){
        String document = getDocument(filePath, fileName);
        return switch (document){
            case "csv" -> new CsvParser(document);
            case "json" -> new JsonParser(document);
            case "pdf" -> new PdfParser(document);
            case "xml" -> new XmlParser(document);
            default ->null;
        };
    }
     // helper function to extract document given file path and file name
    public static String getDocument(String filePath, String fileName){
        // some java code to validate file path and find document, else return error.
        return fileName;
    }
}
