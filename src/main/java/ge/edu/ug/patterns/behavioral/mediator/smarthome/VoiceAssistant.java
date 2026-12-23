package ge.edu.ug.patterns.behavioral.mediator.smarthome;

import java.util.List;

public class VoiceAssistant implements SmartDevice {

    SmartHomeMediator mediator = SmartHomeServerNullObj.getInstance();


    public void connectToTheServer(SmartHomeMediator mediator) {
        this.mediator = mediator;
        mediator.addDevice(List.of(CommandType.NOTIFICATION_COMMANDS), this);
    }

    @Override
    public void receiveCommand(String message) {
        System.out.println("Voice Assistant received command: " + message);

        if (message.contains("light")) {
            mediator.sendCommand(CommandType.LIGHTS_COMMAND, message, this);
        }
        if (message.contains("ac") ||
                message.contains("temperature") ||
                message.contains("cold") ||
                message.contains("hot")) {
            mediator.sendCommand(CommandType.HVAC_COMMAND, message, this);
        }
        if (
                message.contains("tv") ||
                        message.contains("movie") ||
                        message.contains("music") ||
                        message.contains("dance")) {
            mediator.sendCommand(CommandType.ENTERTAINMENT_COMMAND, message, this);
        }
        if (message.contains("security") || message.contains("lock") || message.contains("unlock")) {
            mediator.sendCommand(CommandType.SECURITY_COMMAND, message, this);
        }
    }

    @Override
    public void receiveInfo(String info) {
        System.out.println("Voice Assistant speaking out info: " + info);
    }
}
