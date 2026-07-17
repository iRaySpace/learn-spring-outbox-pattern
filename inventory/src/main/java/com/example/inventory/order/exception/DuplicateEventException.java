package com.example.inventory.order.exception;

public class DuplicateEventException extends RuntimeException {

    private final String eventId;

    public DuplicateEventException(String eventId) {
        super("Event %s already processed by consumer".formatted(eventId));
        this.eventId = eventId;
    }

    public String getEventId() {
        return this.eventId;
    }

}
