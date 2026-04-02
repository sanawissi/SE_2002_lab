interface PublicGateway(){
    public void execute(double a);
}

class BankAPI implements PublicGateway {
    public void execute(double a) { System.out.println("Transaction done."); }
}