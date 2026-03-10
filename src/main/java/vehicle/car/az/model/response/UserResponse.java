package vehicle.car.az.model.response;

import lombok.Data;
import vehicle.car.az.model.enums.Status;

@Data
public class UserResponse {

    private Long id;
    private String username;
    private String password;
    private Status status;
}
