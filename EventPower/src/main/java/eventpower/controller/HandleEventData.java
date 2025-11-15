package eventpower.controller;

import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;


public class HandleEventData {

    List<Object> savedEvents = new ArrayList<>();
    private static final Gson gson = new Gson();



    public HandleEventData(){}

    public void parseEventData(String eventData){
       try {
        Type type = new TypeToken<Map<String, Object>>(){}.getType();
        Map<String, Object> parsedData = gson.fromJson(eventData, type);

        System.out.println("Parsed event data: " + parsedData);

    } catch (JsonSyntaxException e) {
        System.err.println("Invalid JSON: " + e.getMessage());
    }
    }

    public void saveEvent(Object event){
        savedEvents.add(event);
    }

    public void removeEvent(Object event){
        savedEvents.remove(event);
    }
}