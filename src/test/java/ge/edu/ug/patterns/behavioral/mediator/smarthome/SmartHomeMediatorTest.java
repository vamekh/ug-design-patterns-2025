package ge.edu.ug.patterns.behavioral.mediator.smarthome;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SmartHomeMediatorTest {



    @Test
    void test() {
        SmartHomeMediator smartHomeServer = new SmartHomeServer();

        SmartDevice smartTv = new SmartTv();
        smartTv.connectToTheServer(smartHomeServer);

        SmartDevice smartAc = new SmartAc();
        smartAc.connectToTheServer(smartHomeServer);

        SmartDevice smartCurtain = new SmartCurtain();
        smartCurtain.connectToTheServer(smartHomeServer);

        SmartDevice voiceAssistant = new VoiceAssistant();
        voiceAssistant.connectToTheServer(smartHomeServer);

        //voiceAssistant.receiveCommand("Turn on the lights");
        voiceAssistant.receiveCommand("It is hot in here");

        smartTv.receiveCommand("Play the movie Forest Gump");

    }
}
