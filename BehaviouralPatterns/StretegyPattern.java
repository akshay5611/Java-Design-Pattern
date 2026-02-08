package BehaviouralPatterns;
interface  PaymentStrategy{
    void processPayment();
}
//concrete strategy
class CreditCard implements  PaymentStrategy {
    @Override
    public void processPayment() {
        System.out.println("making payment via Credit card ");
    }
}

class DebitCard implements  PaymentStrategy {
    @Override
    public void processPayment() {
        System.out.println("making payment via Debit card ");

    }
}
class PaymentService{
    private PaymentStrategy paymentStrategy;
    public  void setPaymentStrategy(PaymentStrategy strategy){
        this.paymentStrategy = strategy;
    }

    public void pay(){
        paymentStrategy.processPayment();  //polymorphic method
    }
}
public class StretegyPattern {

    public static void main(String[] args) {

        PaymentService paymentService = new PaymentService();
      //  paymentService.setPaymentStrategy(new CreditCard());
        paymentService.setPaymentStrategy(new DebitCard());
        paymentService.pay();
    }

}
