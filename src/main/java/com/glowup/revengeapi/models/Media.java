package com.glowup.revengeapi.models;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Media {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Enumerated(EnumType.STRING)
    private MediaType type;

    private String url;

    private String caption;

    @ManyToOne
    @JoinColumn(name = "revenge_plan_id")
    private RevengePlan revengePlan;


    
}
