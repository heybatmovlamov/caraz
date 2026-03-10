package vehicle.car.az.dao.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity(name = "photos")
public class CarsPhotosEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String photoUrl;

    @ManyToOne(fetch = FetchType.LAZY)
    private UsersCarEntity car;
}
