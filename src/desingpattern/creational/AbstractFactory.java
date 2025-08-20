package desingpattern.creational;

public class AbstractFactory {
}

interface Documents {
    void print();
}

interface Footer {
    void printFooter();
}

class PdfDocument implements Documents {

    @Override
    public void print() {
        System.out.println("Printing PDF");
    }
}

class WordDocument implements Documents {

    @Override
    public void print() {
        System.out.println("Printing Word");
    }
}

class PdfFooter implements Footer {

    @Override
    public void printFooter() {
        System.out.println("Printing PDF Footer");
    }
}

class WordFooter implements Footer {

    @Override
    public void printFooter() {
        System.out.println("Printing Word Footer");
    }
}

interface DocumentFactory {
    Documents createDocuments();

    Footer creatFooter();
}

class PdfFactory implements DocumentFactory {

    @Override
    public Documents createDocuments() {
        return new PdfDocument();
    }

    @Override
    public Footer creatFooter() {
        return new PdfFooter();
    }
}

class WordFactory implements DocumentFactory {

    @Override
    public Documents createDocuments() {
        return new WordDocument();
    }

    @Override
    public Footer creatFooter() {
        return new WordFooter();
    }

    public static void main(String[] args) {
        DocumentFactory factory = new PdfFactory();
        Documents documents = factory.createDocuments();
        Footer footer = factory.creatFooter();
        documents.print();
        footer.printFooter();
    }
}