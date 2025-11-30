package com.eventpower.view.interfaces;

import com.eventpower.dto.EventDTO;

public interface EventCallback {
    void call(EventDTO event);
}