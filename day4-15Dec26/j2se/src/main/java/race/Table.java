package race;

public class Table implements Runnable{
    public  int x=0;
    @Override
    public void run() {
        for (int i=1; i < 20000; i++) {
            x++;
        }
    }
}
