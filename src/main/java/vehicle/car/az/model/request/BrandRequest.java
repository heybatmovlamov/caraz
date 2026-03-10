package vehicle.car.az.model.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import vehicle.car.az.model.enums.Status;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BrandRequest {

    private String name;
    private Status status;
}
