public interface Switchable(){
   void turnOn():
}
public interface Thermostat(){
    void adjustTemperature(int t);
}
//2.  **Remove Type Checking**: Use polymorphic method calls so `HomeAutomation` doesn't need to know the specific class type.
 public class HomeAutomation {
    public void manage(Object device) {
        // Error If we add 'Light', 'Fan', 'AC', this logic grows forever
        if (device instanceof Switchable) {
            ((Switchable)device).turnOn();
        }
         if (device instanceof Thermostat) {
            ((Thermostat)device).adjustTemperature(24);
        }
    }
}
 
class AirConditioner implements Switchable,Thermostat {
    public void turnOn() { System.out.println("AC On"); }
    public void adjustTemperature(int t) { System.out.println("Temp set to " + t); }
}

class Light implements Switchable {
    public void turnOn() { System.out.println("Light On"); }
}