import parser.*;
public class Main{

    public static void main(String[] args){
        String filePath = "/examplePath";
        String fileName = "xml";

        ParserFactory parserFactory = new ParserFactory();
        parserFactory.getParser(filePath ,fileName);
    }
}