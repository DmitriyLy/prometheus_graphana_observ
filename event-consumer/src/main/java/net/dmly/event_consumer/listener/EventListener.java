package net.dmly.event_consumer.listener;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.dmly.avro.Event;
import net.dmly.event_consumer.entity.EventEntity;
import net.dmly.event_consumer.repository.EventEntityRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import static net.dmly.event_consumer.constants.Constants.EVENT_GROUP;

@Component
@RequiredArgsConstructor
@Slf4j
public class EventListener {

    private final EventEntityRepository eventEntityRepository;

    @KafkaListener(topics = "events", groupId = EVENT_GROUP)
    public void listen(Event event) {
        var eventEntity = EventEntity.builder()
                .uid(event.getUid() == null ? null : event.getUid().toString())
                .subject(event.getSubject() == null ? null : event.getSubject().toString())
                .description(event.getDescription() == null ? null : event.getDescription().toString())
                .build();

        eventEntityRepository.save(eventEntity);

        log.info("Event {} has been saved", eventEntity);
    }

}
