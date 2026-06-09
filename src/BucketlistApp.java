import java.util.Scanner;

public class BucketlistApp {
    public static void main(String[] args) throws Exception {
        
        BucketList bucketList = new BucketList();
        View view = new View();
        Controller controller = new Controller(bucketList, view);

        Scanner scanner = new Scanner(System.in);
        CommandHandler commandHandler = new CommandHandler(controller, scanner);

        commandHandler.run();
        scanner.close();
    }
}
