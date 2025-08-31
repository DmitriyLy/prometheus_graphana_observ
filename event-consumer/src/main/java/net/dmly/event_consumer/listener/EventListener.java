package net.dmly.event_consumer.listener;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.dmly.avro.Event;
import net.dmly.event_consumer.entity.EventEntity;
import net.dmly.event_consumer.repository.EventEntityRepository;
import org.slf4j.MDC;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.Objects;

import static net.dmly.event_consumer.constants.Constants.EVENT_GROUP;

@Component
@RequiredArgsConstructor
@Slf4j
public class EventListener {

    private final EventEntityRepository eventEntityRepository;

    @KafkaListener(topics = "events", groupId = EVENT_GROUP)
    public void listen(Event event) {

        try {
            MDC.put("uid", Objects.toString(event.getUid(), null));
            MDC.put("subject", Objects.toString(event.getSubject(), null));
            MDC.put("description", Objects.toString(event.getDescription(), null));

            log.info("Received event");

            var eventEntity = EventEntity.builder()
                    .uid(Objects.toString(event.getUid(), null))
                    .subject(Objects.toString(event.getSubject(), null))
                    .description(Objects.toString(event.getDescription(), null))
                    .build();

            eventEntityRepository.save(eventEntity);

            log.info("Event  has been saved");
        } finally {
            MDC.clear();
        }
    }

}
