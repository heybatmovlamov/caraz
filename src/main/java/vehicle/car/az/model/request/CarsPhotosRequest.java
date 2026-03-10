package vehicle.car.az.model.request;

import lombok.Data;
import vehicle.car.az.dao.entity.UsersCarEntity;

import java.util.List;

@Data
public class CarsPhotosRequest {

    private List<String> photoUrl;
    private UsersCarEntity car;
}
