package ge.edu.ug.patterns.behavioral.mediator.smarthome;

import java.util.List;

public class SmartTv implements SmartDevice {

    SmartHomeMediator mediator = SmartHomeServerNullObj.getInstance();

    @Override
    public void connectToTheServer(SmartHomeMediator mediator) {
        this.mediator = mediator;
        mediator.addDevice(List.of(CommandType.ENTERTAINMENT_COMMAND), this);
    }

    @Override
    public void receiveCommand(String message) {
        System.out.println("Smart TV received command: " + message);
        if(message.contains("movie")){
            mediator.sendCommand(CommandType.ENTERTAINMENT_COMMAND, message, this);
        }

    }

    @Override
    public void receiveInfo(String info) {
        System.out.println("Smart TV received info: " + info);
    }
}
