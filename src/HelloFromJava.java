import java.util.Scanner;
import java.util.concurrent.*;

public class HelloFromJava {

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService executorService = Executors.newSingleThreadExecutor();
        Scanner scanner = new Scanner(System. in);
        System. out.print("Enter your name: ");
        String name = scanner.nextLine();
        Callable<String> mergeMessageToNameTask = () -> "Hello " + name;
        Future<String> helloToNameResult = executorService.submit(mergeMessageToNameTask);
        System.out.println(helloToNameResult.get());
        executorService.shutdown();
    }

}
