//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        PaymentStrategy upi = new UpiPayment();

        PaymentService upiService =
                new PaymentService(upi);

        upiService.processPayment(1000);

        PaymentStrategy card  = new CardPayment();
        PaymentService cardService =
                new PaymentService(card);

        cardService.processPayment(2000);

    }
}