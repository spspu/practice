package synchronization.block;

public class User implements Runnable{
    private Printer printer;
//    int x;
    int count=0;

    public User(Printer printer) {
        this.printer = printer;
    }

    @Override
    public void run() {
        test();
    }
    public void test(){
        String name = Thread.currentThread().getName();
        for (int i = 0; i < 20000; i++) {
            synchronized (this) {
//                printer.print(name);
//                count++;
            }
            count++;
        }
    }
}
