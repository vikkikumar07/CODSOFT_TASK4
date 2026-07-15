package CODSOFT_TASK4;

import java.util.Scanner;
import java.util.concurrent.*;

public class TimerInput {

    public static int getAnswer(int seconds) {

        ExecutorService executor = Executors.newSingleThreadExecutor();

        Future<Integer> future = executor.submit(() -> {
            Scanner sc = new Scanner(System.in);
            return sc.nextInt();
        });

        try {
            return future.get(seconds, TimeUnit.SECONDS);

        } catch (TimeoutException e) {
            System.out.println("Time Over!");
            future.cancel(true);

        } catch (Exception e) {
            System.out.println("Invalid Input");
        }

        executor.shutdownNow();
        return -1;
    }
}