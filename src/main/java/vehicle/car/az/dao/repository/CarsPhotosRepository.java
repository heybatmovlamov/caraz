package vehicle.car.az.dao.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vehicle.car.az.dao.entity.CarsPhotosEntity;

public interface CarsPhotosRepository extends JpaRepository<CarsPhotosEntity,Long> {
}
