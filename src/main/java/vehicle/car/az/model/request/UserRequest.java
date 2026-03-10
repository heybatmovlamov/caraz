package vehicle.car.az.model.request;

import lombok.Data;
import vehicle.car.az.model.enums.Status;

@Data
public class UserRequest {

    private String username;
    private String password;
    private Status status;
}
