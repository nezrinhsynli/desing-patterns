package desingpattern.behavioral;

public class Strategy {
}

interface PaymentStrategy {
    void pay(int amount);
}

class CreditCardPayment implements PaymentStrategy {

    @Override
    public void pay(int amount) {
        System.out.println("Paid with Credit Card: " + amount);
    }
}

class DebitCardPayment implements PaymentStrategy {

    @Override
    public void pay(int amount) {
        System.out.println("Paid with Debit Card: " + amount);
    }
}

class ShoppingCard {
    private PaymentStrategy paymentStrategy;

    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void checkout(int amount) {
        paymentStrategy.pay(amount);
    }

    public static void main(String[] args) {
        ShoppingCard shoppingCard = new ShoppingCard();
        shoppingCard.setPaymentStrategy(new CreditCardPayment());
        shoppingCard.checkout(50);
        shoppingCard.checkout(10);
    }

}