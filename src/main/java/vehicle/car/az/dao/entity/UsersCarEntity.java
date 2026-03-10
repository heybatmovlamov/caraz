package vehicle.car.az.dao.entity;


import jakarta.persistence.*;
import lombok.Data;
import vehicle.car.az.model.enums.Status;

import java.util.List;

@Entity(name = "cars")
@Data
public class UsersCarEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double price;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "model_id" )
    private ModelEntity model;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private UserEntity users;

    @OneToMany(mappedBy = "car",cascade = {CascadeType.PERSIST, CascadeType.REMOVE},orphanRemoval = true)
    private List<CarsPhotosEntity> photos;

    @Enumerated(EnumType.STRING)
    private Status status;
}

