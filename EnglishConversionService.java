public class EnglishConversationService implements ConversationService {
    public String welcomeMessage() { return "Welcome to the ATM!"; }
    public String enterPINPrompt() { return "Please enter your PIN:"; }
    public String invalidPINMessage() { return "Invalid PIN. Try again!"; }
    public String selectOptionPrompt() { return "Select: 1-Balance 2-Withdraw 3-Deposit 4-Exit"; }
    public String goodbyeMessage() { return "Thank you! Goodbye!"; }
}
