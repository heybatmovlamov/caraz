package vehicle.car.az.model.response;

import lombok.Data;
import vehicle.car.az.model.enums.Status;

import java.util.List;

@Data
public class UserCarResponse {

    private Long id;
    private Double price;
    private Long usersId;
    private Long modelId;
    private String modelName;
    private Long brandId;
    private String brandName;
    private List<String> photoUrls;
    private Status status;
}
