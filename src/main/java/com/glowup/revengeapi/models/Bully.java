package com.glowup.revengeapi.models;
import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Bully {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String nickname;

    @Enumerated(EnumType.STRING)
    private HighSchoolRole role;

    @ManyToOne
    @JoinColumn(name = "clique_id")
    private Clique clique;

    private String bullyingReason;

    private int levelOfAnnoyance;

    @OneToMany(mappedBy = "bully", cascade = CascadeType.ALL)
    private List<RevengePlan> revengePlans;

}
