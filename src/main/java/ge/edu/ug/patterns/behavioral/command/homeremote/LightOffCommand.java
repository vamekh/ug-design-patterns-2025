package ge.edu.ug.patterns.behavioral.command.homeremote;

import java.util.ArrayDeque;
import java.util.Deque;

// Concrete Command: binds the "light off" button to the SmartLightBulb receiver.
public class LightOffCommand implements Command {
    private final SmartLightBulb smartLightBulb;
    // Receiver state before each execute(): undo() restores it instead of blindly calling the opposite.
    // A stack, because the same button can be pressed several times before undoing.
    private final Deque<Boolean> previousStates = new ArrayDeque<>();

    public LightOffCommand(SmartLightBulb smartLightBulb) {
        this.smartLightBulb = smartLightBulb;
    }

    @Override
    public void execute() {
        previousStates.push(smartLightBulb.isOn());
        smartLightBulb.switchOff();
    }

    @Override
    public void undo() {
        if (previousStates.pop()) {
            smartLightBulb.switchOn();
        } else {
            smartLightBulb.switchOff();
        }
    }
}
