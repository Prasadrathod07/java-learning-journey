package lowleveldesign.solid.lsp;

public class PdfDocuments extends PrintDocument{

    public PdfDocuments(String print) {
        super(print);
    }

    @Override
    public void open(String filename){
        System.out.println("Opened the documents");
    }

    @Override
    public void save(String filename){
        System.out.println("Save the documents");
    }

    @Override
    public void Print(String filename){
        System.out.println("Print the documents");
    }
}
