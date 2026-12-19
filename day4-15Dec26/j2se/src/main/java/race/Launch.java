package race;

public class Launch {
    public static void main(String[] args) {
        Table table = new Table();
        Thread t1 = new Thread(table);
        Thread t2 = new Thread(table);

        t1.setName("raju");
        t2.setName("kaju");

        t1.start();
        t2.start();

        System.out.println(table.x);
    }
}
