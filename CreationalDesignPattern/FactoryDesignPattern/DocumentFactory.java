package CreationalDesignPattern.FactoryDesignPattern;

public class DocumentFactory {
    public static Document createDocument(String type){
        switch (type){
            case "html":
                return new HTMLDocument();
            case "word":
               return  new WordDocument();
            case "pdf":
                return new PDFDocument();
            default:
                throw new IllegalArgumentException("Unknown document type ");

        }
    }
}
