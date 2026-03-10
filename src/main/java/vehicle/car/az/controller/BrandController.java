package vehicle.car.az.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vehicle.car.az.model.request.BrandRequest;
import vehicle.car.az.model.response.BrandResponse;
import vehicle.car.az.service.BrandService;

import java.util.List;

@RestController
@RequestMapping("/brands")
@RequiredArgsConstructor
public class BrandController {

    private final BrandService brandService;

    @PostMapping
    public ResponseEntity<BrandResponse> save(@RequestBody BrandRequest request){
        return ResponseEntity.ok(brandService.create(request));
    }

    @GetMapping
    public ResponseEntity<List<BrandResponse>> findAll(){
        return ResponseEntity.ok(brandService.getAll());
    }
}
