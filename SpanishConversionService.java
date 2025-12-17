public class SpanishConversationService implements ConversationService {
    public String welcomeMessage() { return "¡Bienvenido al cajero!"; }
    public String enterPINPrompt() { return "Por favor ingrese su PIN:"; }
    public String invalidPINMessage() { return "PIN inválido. ¡Intenta otra vez!"; }
    public String selectOptionPrompt() { return "Seleccione: 1-Saldo 2-Retirar 3-Depositar 4-Salir"; }
    public String goodbyeMessage() { return "¡Gracias! ¡Adiós!"; }
}
