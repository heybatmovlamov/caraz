package vehicle.car.az.dao.repository;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import vehicle.car.az.dao.entity.UserEntity;

import java.util.List;

public interface UserRepository extends JpaRepository<UserEntity, Long> {

    @EntityGraph(attributePaths = {"usersCars.model", "usersCars.model.brand"})
    List<UserEntity> findAll();
}
