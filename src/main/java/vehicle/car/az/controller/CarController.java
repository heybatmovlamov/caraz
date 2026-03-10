package vehicle.car.az.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vehicle.car.az.model.request.CarRequest;
import vehicle.car.az.model.response.UserCarResponse;
import vehicle.car.az.service.UserCarService;

import java.util.List;

@RestController
@RequestMapping("/cars")
@RequiredArgsConstructor
public class CarController {

    private final UserCarService service;

    @GetMapping
    public ResponseEntity<List<UserCarResponse>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<UserCarResponse> create(@ModelAttribute CarRequest request) {
        return ResponseEntity.ok(service.createCar(request));
    }
}
