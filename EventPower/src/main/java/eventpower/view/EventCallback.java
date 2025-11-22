package eventpower.view;

import eventpower.entity.Event;

public interface EventCallback {
    void call(Event event);
}