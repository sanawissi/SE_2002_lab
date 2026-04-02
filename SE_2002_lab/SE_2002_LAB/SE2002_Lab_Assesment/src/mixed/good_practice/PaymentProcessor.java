public class PaymentProcessor(){
    public void pay(PublicGateway x , double amount){
        x.execute(amount);
    }
}