package by.tami.ticketservice.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaTopicsConfig {
    public static final String TICKET_CANCELLED_TOPIC = "ticket.cancelled";
    public static final String TICKET_EXPIRED_TOPIC = "ticket.cancelled";

    @Bean
    public NewTopic ticketExpiredTopic() {
        return TopicBuilder.name(TICKET_EXPIRED_TOPIC)
                .partitions(3)
                .replicas(1)
                .build();
    }

    @Bean
    public NewTopic ticketCancelledTopic() {
        return TopicBuilder.name(TICKET_CANCELLED_TOPIC)
                .partitions(3)
                .replicas(1)
                .build();
    }

}
