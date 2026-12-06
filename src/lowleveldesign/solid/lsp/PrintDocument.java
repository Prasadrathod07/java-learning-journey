package lowleveldesign.solid.lsp;

public abstract class PrintDocument extends Document{

    String printDoc;
    public PrintDocument(String printDoc){
        super(printDoc);
        this.printDoc = printDoc;
    }

    public String getPrint() {
        return printDoc;
    }

    public void setPrint(String print) {
        this.printDoc = printDoc;
    }

    public void printDoc(String filename){
        System.out.println("Printing documents");
    }

    public abstract void Print(String filename);
}
