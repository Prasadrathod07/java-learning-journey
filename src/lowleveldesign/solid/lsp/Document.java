package lowleveldesign.solid.lsp;

public class Document {

    String open;
    String save;

    Document(String open){
        this.open = open;
        this.save = save;
    }

    public String getOpen(){
        return open;

    }

    public String getSave(){
        return save;
    }

    public void setOpen(String open){
        this.open = open;
    }

    public void setSave(String save){
        this.open = open;
    }


    public void open(String filename){
        System.out.println("Openign the documents");
    }

    public void save(String filename){
        System.out.println("Save the documents");
    }

}
