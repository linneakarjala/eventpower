package eventpower.view;

import eventpower.model.Event;

public interface EventCallback {
    void call(Event event);
}