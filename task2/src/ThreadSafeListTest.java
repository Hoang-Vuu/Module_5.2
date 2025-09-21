public class ThreadSafeListTest {
    public static void main(String[] args) {
        Main<String> safeList = new Main<>();

        Runnable adder = () -> {
            for (int i = 0; i < 1000; i++) {
                safeList.add(Thread.currentThread().getName() + "-Item" + i);
            }
        };

        Runnable remover = () -> {
            for (int i = 0; i < 500; i++) {
                safeList.remove(Thread.currentThread().getName() + "-Item" + i);
            }
        };

        Thread t1 = new Thread(adder, "Adder-1");
        Thread t2 = new Thread(adder, "Adder-2");
        Thread t3 = new Thread(remover, "Remover-1");
        Thread t4 = new Thread(remover, "Remover-2");

        t1.start();
        t2.start();
        t3.start();
        t4.start();

        try {
            t1.join();
            t2.join();
            t3.join();
            t4.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Final size of the list: " + safeList.size());

        System.out.println("Sample elements: " + safeList.getSnapshot().subList(0, Math.min(10, safeList.size())));
    }
}
