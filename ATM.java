import java.util.Scanner;

public class ATM {
    private double balance = 1000.0;
    private ConversationService convo;

    public ATM(ConversationService convo) {
        this.convo = convo;
    }

    public void start() {
        Scanner sc = new Scanner(System.in);
        System.out.println(convo.welcomeMessage());
        System.out.println(convo.enterPINPrompt());
        String pin = sc.nextLine();
        if (!pin.equals("1234")) {
            System.out.println(convo.invalidPINMessage());
            return;
        }
        while (true) {
            System.out.println(convo.selectOptionPrompt());
            int choice = sc.nextInt();
            if (choice == 1) {
                System.out.println("Balance: " + balance);
            } else if (choice == 2) {
                System.out.print("Amount to withdraw: ");
                double amt = sc.nextDouble();
                if (amt <= balance) balance -= amt;
            } else if (choice == 3) {
                System.out.print("Amount to deposit: ");
                balance += sc.nextDouble();
            } else {
                System.out.println(convo.goodbyeMessage());
                break;
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Choose language (E/SP): ");
        String lang = sc.nextLine().trim().toUpperCase();
        ConversationService convo;
        if (lang.equals("SP")) {
            convo = new SpanishConversationService();
        } else {
            convo = new EnglishConversationService();
        }
        ATM atm = new ATM(convo);
        atm.start();
    }
}
