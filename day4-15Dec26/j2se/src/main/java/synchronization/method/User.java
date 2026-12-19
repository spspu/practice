package synchronization.method;

public class User implements Runnable{
    private Printer printer;
//    int x;
//    int count;

    public User(Printer printer) {
        this.printer = printer;
    }

    @Override
    public void run() {
        String name = Thread.currentThread().getName();
        printer.print(name);
    }
}
