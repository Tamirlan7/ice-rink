package by.tami.sessionservice.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaTopicsConfig {

    @Bean
    NewTopic ticketCancelledDlt() {
        return TopicBuilder.name("ticket.cancelled-dlt").partitions(3).replicas(1).build();
    }

    @Bean
    NewTopic ticketExpiredDlt() {
        return TopicBuilder.name("ticket.expired-dlt").partitions(3).replicas(1).build();
    }

}
