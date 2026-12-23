package ge.edu.ug.patterns.behavioral.mediator.smarthome;

import java.util.List;

public class SmartAc implements SmartDevice{

    @Override
    public void connectToTheServer(SmartHomeMediator mediator) {
        mediator.addDevice(List.of(CommandType.HVAC_COMMAND), this);
    }

    @Override
    public void receiveCommand(String message) {
        System.out.println("Smart AC received command: " + message);
    }

    @Override
    public void receiveInfo(String info) {
        System.out.println("Smart AC received info: " + info);
    }
}
