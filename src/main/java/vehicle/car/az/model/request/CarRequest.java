package vehicle.car.az.model.request;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;
import vehicle.car.az.model.enums.Status;

import java.util.List;

@Data
public class CarRequest {

    private Double price;
    private Long model;
    private Long users;
    private Status status;
    private List<MultipartFile> images;
}
