package net.dmly.event_consumer.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "event_entity")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = {"id"})
@Builder
@ToString
public class EventEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String uid;
    private String subject;
    private String description;
}
