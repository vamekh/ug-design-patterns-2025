package ge.edu.ug.patterns.behavioral.mediator.smarthome;

public interface SmartDevice {
    void connectToTheServer(SmartHomeMediator mediator);
    void receiveCommand(String message);
    void receiveInfo(String info);
}
