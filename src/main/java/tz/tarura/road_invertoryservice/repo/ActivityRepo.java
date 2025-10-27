package tz.tarura.road_invertoryservice.repo;


import org.springframework.data.jpa.repository.JpaRepository;
import tz.tarura.road_invertoryservice.model.Activity;

public interface ActivityRepo extends JpaRepository<Activity,Long> {

}
