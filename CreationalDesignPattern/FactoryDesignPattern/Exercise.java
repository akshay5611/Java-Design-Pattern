package CreationalDesignPattern.FactoryDesignPattern;

public class Exercise {

    public static void main(String[] args) {

        Document document = DocumentFactory.createDocument("pdf");
        document.displayType();

    }


}
