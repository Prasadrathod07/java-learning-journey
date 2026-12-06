package lowleveldesign.solid.lsp;

public class TextDocuments extends Document{
    TextDocuments(String open) {
        super(open);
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
