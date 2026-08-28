class Mythread extends Thread {
    @Override
    public void run() {
        System.out.println("this is thread");

    }
    public void start() {
        System.out.println("this is start thread");
    }
}
public class threads {
    public static void main(String[] args) {
        Mythread mythread = new Mythread();
        mythread.start();
        System.out.println("this is main thread");
    }
}