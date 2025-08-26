package net.dmly.event_producer.services;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.dmly.avro.Event;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
@Slf4j
public class EventProducerService {

    private final KafkaTemplate<String, Event> kafkaTemplate;

    @Value("${event.topic}")
    private String topic;

    @Scheduled(fixedRate = 2, timeUnit = TimeUnit.SECONDS)
    public void sendAutoEvent() {
        Event event = Event.newBuilder()
                .setUid(UUID.randomUUID().toString())
                .setSubject("subject")
                .setDescription("description")
                .build();

        ProducerRecord<String, Event> producerRecord = new ProducerRecord<>(topic, event.getUid().toString(), event);

        kafkaTemplate.send(producerRecord);

        log.info("Sent event: {} to kafka topic: {}", event, topic);
    }

}
