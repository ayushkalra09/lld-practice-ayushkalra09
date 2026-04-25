package BehaviouralPatterns.StrategyPattern;

interface PaymentStrategy{
    void processPayment();
}

//Concrete Strategy: Credit Card
class CreditCardPayment implements PaymentStrategy{

    @Override
    public void processPayment() {
        System.out.println("Making payment via credit card.");
    }
}

//Concrete Strategy: Debit Card
class DebitCardPayment implements PaymentStrategy{

    @Override
    public void processPayment() {
        System.out.println("Making payment via debit card.");
    }
}

class PaymentService2{
    private PaymentStrategy strategy;

    public void setPaymentStrategy(PaymentStrategy strategy){
        this.strategy = strategy;
    }

    public void pay(){
        strategy.processPayment();  //Polymorphic behaviour
    }
}

public class StrategyPattern {
    public static void main(String[] args) {
        PaymentService2 paymentService2 = new PaymentService2();

        paymentService2.setPaymentStrategy(new CreditCardPayment());
        paymentService2.pay();

        paymentService2.setPaymentStrategy(new DebitCardPayment());
        paymentService2.pay();
    }
}
