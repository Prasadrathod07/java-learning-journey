package lowleveldesign.solid.lsp;

public class Main {
    static void main(String[] args) {

        PrintDocument open = new PdfDocuments("sample.pdf");
        open.save("save the document");
        open.printDoc("Print documents");

        Document text = new TextDocuments("note.text");
        text.open("Open the documents");
        text.save("saved the documents");
//        text.printDoc --> compile error
    }
}
