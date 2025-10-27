package tz.tarura.road_invertoryservice.repo;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tz.tarura.road_invertoryservice.model.Evidence;

@Repository
public interface EvidenceRepo extends JpaRepository<Evidence,Long> {

}
