package CreationalDesignPattern.FactoryDesignPattern;

public class PDFDocument implements  Document{
    @Override
    public void displayType() {
        System.out.println("Displaying PDF document ");
    }
}
