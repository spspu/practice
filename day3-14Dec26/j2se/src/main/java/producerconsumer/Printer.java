package producerconsumer;

public class Printer {

    private boolean isStart;


    public synchronized void sender(String name) {
        for (int i = 1; i < 11; i++) {
            while (isStart==true) {
                try {
                    wait();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            System.out.println(name+" - produce data ......");
            isStart=true;
            notify();
        }
    }

    public synchronized void receiver(String name) {
        for (int i = 1; i < 11; i++) {
            while (isStart==false) {
                try {
                    wait();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            System.out.println(name+" - consume data ......");
            isStart=false;
            notify();
        }
    }
}

