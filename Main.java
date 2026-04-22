import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        System.setErr(new PrintStream(System.err, true, StandardCharsets.UTF_8));

        Thread firstDigitThread = createDelayedDigitThread("1", 1000);
        Thread secondDigitThread = createDelayedDigitThread("2", 2000);
        Thread thirdDigitThread = createDelayedDigitThread("3", 3000);

        // Стартуємо всі потоки майже одночасно.
        firstDigitThread.start();
        secondDigitThread.start();
        thirdDigitThread.start();

        // Очікуємо завершення кожного потоку, щоб програма не завершилась раніше.
        firstDigitThread.join();
        secondDigitThread.join();
        thirdDigitThread.join();

        System.out.println("Роботу потоків завершено.");
    }

    private static Thread createDelayedDigitThread(String digit, long delayMillis) {
        return new Thread(() -> {
            try {
                Thread.sleep(delayMillis);
                System.out.println(digit);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Потік з цифрою " + digit + " було перервано.");
            }
        });
    }
}
