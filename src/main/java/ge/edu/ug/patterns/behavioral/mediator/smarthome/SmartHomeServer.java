package ge.edu.ug.patterns.behavioral.mediator.smarthome;

import java.util.List;
import java.util.Map;

public class SmartHomeServer implements SmartHomeMediator {
    private Map<CommandType, List<SmartDevice>> deviceMap = new java.util.HashMap<>();


    @Override
    public void addDevice(List<CommandType> commandTypes, SmartDevice device) {
        for (CommandType type : commandTypes) {
            deviceMap.computeIfAbsent(type, k -> new java.util.ArrayList<>()).add(device);
        }
    }

    @Override
    public void removeDevice(SmartDevice device) {
        for (List<SmartDevice> devices : deviceMap.values()) {
            devices.remove(device);
        }
    }

    @Override
    public void sendCommand(CommandType type, String message, SmartDevice initiator) {
        List<SmartDevice> devices = deviceMap.get(type);
        if (devices != null) {
            for (SmartDevice device : devices) {
                if(device != initiator){
                    device.receiveCommand(message);
                }
            }
        }
    }
}
