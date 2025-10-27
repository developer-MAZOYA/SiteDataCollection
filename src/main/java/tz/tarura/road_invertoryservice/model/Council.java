package tz.tarura.road_invertoryservice.model;


import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
public class Council {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long councilId;
git
    private String councilName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "regionId", referencedColumnName = "regionId")
    @JsonBackReference(value = "council-region")
    private Region region;

}
