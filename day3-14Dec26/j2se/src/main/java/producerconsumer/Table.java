package producerconsumer;

public class Table implements Runnable{
    private Printer printer;

    public Table(Printer printer) {
        this.printer = printer;
    }

    @Override
    public void run() {
        String name = Thread.currentThread().getName();
        if (name.equals("raju")) {
            printer.sender(name);
        }else
            printer.receiver(name);
    }
}
