package by.tami.skateservice.kafka.listener;

import by.tami.skateservice.kafka.event.TicketCancelledEvent;
import by.tami.skateservice.kafka.event.TicketExpiredEvent;
import by.tami.skateservice.service.SkateService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class TicketEventsListener {
    public static final String TICKET_EXPIRED_TOPIC = "ticket.cancelled";
    public static final String TICKET_CANCELLED_TOPIC = "ticket.cancelled";
    private final ObjectMapper objectMapper;
    private final SkateService skateService;

//    @KafkaListener(topics = TICKET_EXPIRED_TOPIC)
//    public void onTicketExpired(String message) {
//        TicketExpiredEvent event = objectMapper.readValue(message, TicketExpiredEvent.class);
//        sessionSeatService.releaseSeats(List.of(event.ticketId()));
//        log.info("Released seats for expired ticket {}", event.ticketId());
//    }

    @KafkaListener(topics = TICKET_CANCELLED_TOPIC)
    public void onTicketCancelled(String payload) {
        TicketCancelledEvent event = objectMapper.readValue(payload, TicketCancelledEvent.class);
//        skateService.releaseSkates(List.of(event.ticketId()));
        log.info("Released seats for cancelled ticket {}", event.ticketId());
    }
}
