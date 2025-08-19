package com.glowup.revengeapi.models;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RevengePlan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    private Boolean isExecuted;

    private LocalDate datePlanned;

    @Enumerated(EnumType.STRING)
    private SuccessLevel successLevel;

    @ManyToOne
    @JoinColumn(name = "bully_id")
    private Bully bully;

    @OneToMany(mappedBy = "revengePlan", cascade = CascadeType.ALL)
    private List<Media> mediaList;
}
