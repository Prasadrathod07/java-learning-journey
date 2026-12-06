package lowleveldesign.solid.lsp;

public class WordsDocuments extends PrintDocument{
    public WordsDocuments(String print) {
        super(print);
    }

    @Override
    public void Print(String filename) {
        System.out.println("Print the documents");
    }

    @Override
    public void open(String filename){
        System.out.println("Opened the documents");
    }

    @Override
    public void save(String filename){
        System.out.println("Save the documents");
    }

}
