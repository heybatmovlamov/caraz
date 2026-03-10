package vehicle.car.az.dao.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vehicle.car.az.dao.entity.ModelEntity;

public interface ModelRepository extends JpaRepository<ModelEntity,Long> {
}
