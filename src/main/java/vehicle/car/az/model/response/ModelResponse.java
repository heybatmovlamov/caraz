package vehicle.car.az.model.response;

import lombok.Data;
import vehicle.car.az.model.enums.Status;

@Data
public class ModelResponse {

    private Long id;
    private String name;
    private Long brand;
    private Status status;
}
