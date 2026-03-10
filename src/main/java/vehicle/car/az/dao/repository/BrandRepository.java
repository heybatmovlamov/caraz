package vehicle.car.az.dao.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vehicle.car.az.dao.entity.BrandEntity;

public interface BrandRepository extends JpaRepository<BrandEntity,Long> {
}
