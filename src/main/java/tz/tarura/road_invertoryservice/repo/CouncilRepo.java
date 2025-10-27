package tz.tarura.road_invertoryservice.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tz.tarura.road_invertoryservice.model.Council;


@Repository
public interface CouncilRepo extends JpaRepository<Council,Long> {

}
