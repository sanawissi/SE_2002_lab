public class Logger extends PaymentProcessor{
    try (FileWriter writer = new FileWriter("log.txt")) {
            writer.write("Paid: " + amount);
        } catch (Exception e) { e.printStackTrace(); }
    }
}