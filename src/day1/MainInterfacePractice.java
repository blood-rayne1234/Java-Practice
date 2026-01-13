package day1;

import java.util.ArrayList;

interface Wiconnect{
    void connectToNetwork();
}

interface VoiceControl{
    void listenForCommands();
}

class SmartSpeaker implements Wiconnect,VoiceControl{
    @Override
    public void connectToNetwork(){
        System.out.println("Wiconnect interface");
    }

    @Override
    public void listenForCommands(){
        System.out.println("voice control interface");
    }
}

class OldRadio implements Wiconnect{
    @Override
    public void connectToNetwork(){
        System.out.println("Wiconnect interface");
    }
}

public class MainInterfacePractice {
    public static void main(String[] args) {

        Wiconnect device = new SmartSpeaker();
        device.connectToNetwork();

        ArrayList<Wiconnect> list = new ArrayList<>();
        list.add(new SmartSpeaker());
        list.add(new OldRadio());

        for (Wiconnect d: list){
            d.connectToNetwork();

            if(d instanceof SmartSpeaker){
                ((SmartSpeaker)d).listenForCommands();
            }
        }
    }
}
