package synchronization.method;

public class Launch {
    public static void main(String[] args) {
        Printer printer1 = new Printer();
        Printer printer2=new Printer();
        User user1 = new User(printer2);
        User user2 = new User(printer1);
        Thread t1 = new Thread(user1);
        Thread t2 = new Thread(user1);

        t1.setName("raju");
        t2.setName("kaju");

        t1.start();
        t2.start();

//        System.out.println("sycnhronized: "+printer1.print().x);
//        System.out.println("collision: "+pri.x);
    }
}
