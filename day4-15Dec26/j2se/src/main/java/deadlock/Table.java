package deadlock;

public class Table implements Runnable {
    private String res1="RESOURCE1";
    private String res2="RESOURCE2";
    private String res3="RESOURCE3";
    @Override
    public void run() {
        String name = Thread.currentThread().getName();
        if (name.equals("raju")) {
            synchronized (res1) {
                System.out.println(name+" - access "+res1);
                synchronized (res2) {
                    System.out.println(name+" - access "+res2);
                    synchronized (res3) {
                        System.out.println(name+" - access "+res3);
                    }
                }
            }
        }else {
            synchronized (res3) {
                System.out.println(name+" - access "+res3);
                synchronized (res2) {
                    System.out.println(name+" - access "+res2);
                    synchronized (res1) {
                        System.out.println(name+" - access "+res1);
                    }
                }
            }
        }



    }
}
