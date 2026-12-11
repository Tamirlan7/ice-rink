package by.tami.skateservice.kafka.event;

import java.time.Instant;
import java.util.UUID;

public record TicketCancelledEvent(
        UUID eventId,
        Long ticketId,
        Instant occurredAt
) {}
