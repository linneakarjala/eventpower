package eventpower;

import java.util.List;
import java.util.ArrayList;


public class HandleEventData {

    List<Object> savedEvents = new ArrayList<>();

    public HandleEventData(){}

    public void parseEventData(String eventData){

    }

    public void saveEvent(Object event){
        savedEvents.add(event);
    }

    public void removeEvent(Object event){
        savedEvents.remove(event);
    }
}
