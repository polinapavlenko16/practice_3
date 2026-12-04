public class StopWatch {
    private long startTime;
    private long endTime;
    private boolean running = false;

    public void start() {
        startTime = System.currentTimeMillis();
        running = true;
    }

    public void stop() {
        if (running) {
            endTime = System.currentTimeMillis();
            running = false;
        }
    }

    public long getElapsedTime() {
        if (running) {
            return System.currentTimeMillis() - startTime;
        }
        return endTime - startTime;
    }

    public static void main(String[] args) {
        StopWatch sw = new StopWatch();
        sw.start();

        long sum = 0;
        for (int i = 0; i < 100_000; i++) {
            sum += Math.sqrt(i);
        }

        sw.stop();
        System.out.println("Сумма корней: " + sum);
        System.out.println("Время выполнения: " + sw.getElapsedTime() + " мс");
    }
}
