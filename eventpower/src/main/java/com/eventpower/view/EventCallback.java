package com.eventpower.view;

import com.eventpower.dto.EventDTO;

public interface EventCallback {
    void call(EventDTO event);
}