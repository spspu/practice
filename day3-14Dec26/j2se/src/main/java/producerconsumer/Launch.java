package producerconsumer;

public class Launch {
    static void main(String[] args) {
        Printer printer = new Printer();
        Table table = new Table(printer);
        Thread t1 = new Thread(table);
        Thread t2=new Thread(table);

        t1.setName("raju");
        t2.setName("kaju");

        t1.start();
        t2.start();
    }
}
