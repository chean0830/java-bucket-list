import java.util.Scanner;

public class CommandHandler {
    
    private Controller controller;
    private Scanner scanner;

    public CommandHandler(Controller controller, Scanner scanner) {
        this.controller = controller;
        this.scanner = scanner;
    }

    public void run() {

        controller.listBucket();

        while (true) {
            System.out.print("blist> ");
            String userInput = scanner.nextLine().trim();
            String[] parsedInput = userInput.split(" ", 2);
            String command = parsedInput[0];
            String arg = parsedInput.length > 1 ? parsedInput[1] : "";

            try {
            switch (command) {
                case "list":
                    controller.listBucket();
                    break;
                case "add" :
                    controller.addNewList(arg);
                    break;
                case "drop" :
                    controller.dropList(Integer.parseInt(arg));
                    break;
                case "pass" :
                    controller.passList(Integer.parseInt(arg));
                    break;
                case "end" : 
                    System.out.println("앱을 종료합니다");
                    return;
                    default: 
                    System.out.println("잘못된 명령어");
                }
            } catch (Exception e) {
                System.out.println("오류: " + e.getMessage());
            }
        }
    }
}
