package structuralpattern;

interface Printer{
    public void print();
}

class LegacyPrinter{
    void printDocument(){
        System.out.println("Printing legacy document");
    }
}

class PrinterAdapter implements Printer {

    private LegacyPrinter legacyPrinter;

    public  PrinterAdapter(LegacyPrinter legacyPrinter){
        this.legacyPrinter = legacyPrinter;
    }
    @Override
    public void print() {
        legacyPrinter.printDocument();
    }
}
  public class AdapterPattern {

    public static void main(String[] args) {
        LegacyPrinter printer = new LegacyPrinter();
        PrinterAdapter adapter = new PrinterAdapter(printer);
        adapter.print();;
    }


}
