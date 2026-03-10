package vehicle.car.az.dao.repository;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import vehicle.car.az.dao.entity.UsersCarEntity;

import java.util.List;

public interface UserCarRepository extends JpaRepository<UsersCarEntity,Long> {

    @EntityGraph(attributePaths = {"model", "model.brand","photos"})
    List<UsersCarEntity> findAll();
}
