package dev.sathya.ISP;

class Document{

}

interface Machine{
    void print(Document d);
    void fax(Document d) throws Exception;
    void scan(Document d);
}

class MultiFunctionPrinter implements Machine {

    @Override
    public void print(Document d) {

    }

    @Override
    public void fax(Document d) {

    }

    @Override
    public void scan(Document d) {

    }
}

interface Printer{
    void print(Document d);
}

interface scanner{
    void scan(Document d);
}

class JustPrinter implements Printer{
    @Override
    public void print(Document d) {

    }
}

class PhotoCopies implements Printer, scanner{
    @Override
    public void print(Document d) {

    }

    @Override
    public void scan(Document d) {

    }
}


interface MultiFunctionDevice extends Printer, scanner{

}

class MultiFunctionMachine implements MultiFunctionDevice{

    private Printer printer;
    private scanner scanner;

    public MultiFunctionMachine(Printer printer, scanner scanner) {
        this.printer = printer;
        this.scanner = scanner;
    }

    @Override
    public void print(Document d) {
        printer.print(d);
    }

    @Override
    public void scan(Document d) {
        scanner.scan(d);
    }
}

public class ISP {

}


class OldFashionedPrinter implements Machine {
    @Override
    public void print(Document d) {

    }

    @Override
    public void fax(Document d) {
        throw new Exception();
    }

    @Override
    public void scan(Document d) {

    }
}