package vehicle.car.az.model.response;

import lombok.Data;
import vehicle.car.az.model.enums.Status;

@Data
public class BrandResponse {

    private Long id;
    private String name;
    private Status status;
}
