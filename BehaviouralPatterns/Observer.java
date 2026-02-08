package BehaviouralPatterns;

import java.util.ArrayList;
import java.util.List;

interface Observers {
    public void update(float temp);
}

interface Subject {
    void attach(Observers obs);
    void detach(Observers obs);
    void notifyObserver();
}

//concrete station
class WheatherStation implements Subject{
    private float temperature;
    private List<Observers> oberserverList;
    public WheatherStation(){
        oberserverList = new ArrayList<>();
        notifyObserver();
    }
    @Override
    public void attach(Observers obs) {
        oberserverList.add(obs);
    }
    @Override
    public void detach(Observers obs) {
        oberserverList.remove(obs);
    }
    @Override
    public void notifyObserver() {
        for(Observers ob : oberserverList){
           ob.update(temperature);

        }
    }
}

 class DisplayDevice implements Observers{
    @Override
    public void update(float temp) {
        System.out.println("Updated device with temp "+ temp);
    }
}


public class Observer {

    public static void main(String[] args) {

        WheatherStation station = new WheatherStation();
        Observers device = new DisplayDevice();

        device.update(24 );


    }
}
