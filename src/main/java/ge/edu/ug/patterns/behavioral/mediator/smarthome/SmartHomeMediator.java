package ge.edu.ug.patterns.behavioral.mediator.smarthome;

import java.util.List;

public interface SmartHomeMediator {
    void addDevice(List<CommandType> commandTypes, SmartDevice device);
    void removeDevice(SmartDevice device);

    void sendCommand(CommandType type, String message, SmartDevice initiator);
}
