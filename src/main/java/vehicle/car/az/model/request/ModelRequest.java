package vehicle.car.az.model.request;

import lombok.Data;
import vehicle.car.az.model.enums.Status;

@Data
public class ModelRequest {

    private String name;
    private Long brand;
    private Status status;
}
