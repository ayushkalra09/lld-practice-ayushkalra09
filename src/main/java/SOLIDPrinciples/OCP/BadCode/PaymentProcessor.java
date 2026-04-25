package SOLIDPrinciples.OCP.BadCode;

public class PaymentProcessor {

    public void processPayment(String paymentMethod, double amount){
        if(paymentMethod.equals("CreditCard")){
            //business logic
            System.out.println("Making payment via Credit card : "+amount);
        }
        else if(paymentMethod.equals("DebitCard")){
            //business logic
            System.out.println("Making payment via Debit card : "+amount);
        }
        else if(paymentMethod.equals("Paypal")){
            //business logic
            System.out.println("Making payment via Paypal : "+amount);
        }
        else{
            throw new IllegalArgumentException("Unsupported payment method "+paymentMethod);
        }
    }
}
