package ge.edu.ug.patterns.behavioral.mediator.smarthome;

import java.util.List;

public class SmartCurtain implements SmartDevice{
    @Override
    public void connectToTheServer(SmartHomeMediator mediator) {
        mediator.addDevice(List.of(CommandType.LIGHTS_COMMAND, CommandType.ENTERTAINMENT_COMMAND), this);
    }

    @Override
    public void receiveCommand(String message) {
        System.out.println("Smart Curtain received command: " + message);
    }

    @Override
    public void receiveInfo(String info) {
        System.out.println("Smart Curtain received info: " + info);
    }
}
