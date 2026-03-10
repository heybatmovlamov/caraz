package vehicle.car.az.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vehicle.car.az.model.request.ModelRequest;
import vehicle.car.az.model.response.ModelResponse;
import vehicle.car.az.service.ModelService;

import java.util.List;

@RestController
@RequestMapping("/model")
@RequiredArgsConstructor
public class ModelController {

    private final ModelService modelService;

    @PostMapping
    public ResponseEntity<ModelResponse> createModel(@RequestBody ModelRequest request) {
        return ResponseEntity.ok(modelService.createModel(request));
    }

    @GetMapping
    public ResponseEntity<List<ModelResponse>> getAll() {
        return ResponseEntity.ok(modelService.findAll());
    }
}
