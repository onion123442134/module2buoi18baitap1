public class NumberGenerator implements Runnable {
    @Override
    public void run() {
        try {
            for (int i = 0; i <= 10; i++) {
                System.out.println("Thread: " + Thread.currentThread().getName() +
                        " | Số: " + i +
                        " | HashCode: " + this.hashCode());
                Thread.sleep(500);
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
