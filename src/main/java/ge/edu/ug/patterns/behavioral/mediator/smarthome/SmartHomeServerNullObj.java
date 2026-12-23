package ge.edu.ug.patterns.behavioral.mediator.smarthome;

import java.util.List;

public class SmartHomeServerNullObj implements SmartHomeMediator {
    private static final SmartHomeServerNullObj instance = new SmartHomeServerNullObj();
    private SmartHomeServerNullObj(){

    }

    public static SmartHomeServerNullObj getInstance(){
        return instance;
    }

    @Override
    public void addDevice(List<CommandType> commandTypes, SmartDevice device) {
        System.out.println("Device cannot be added since the server is not configured.");
    }

    @Override
    public void removeDevice(SmartDevice device) {
        System.out.println("Device cannot be removed since the server is not configured.");
    }

    @Override
    public void sendCommand(CommandType type, String message, SmartDevice initiator) {
        System.out.println("Command cannot be sent since the server is not configured.");
    }
}
