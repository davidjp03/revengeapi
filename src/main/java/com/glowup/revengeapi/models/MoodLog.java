package com.glowup.revengeapi.models;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MoodLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate date;

    private int moodLevel; // 1 to 10 scale

    @Column(columnDefinition = "TEXT")
    private String note;

}
