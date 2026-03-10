package vehicle.car.az.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vehicle.car.az.dao.entity.ModelEntity;
import vehicle.car.az.dao.repository.ModelRepository;
import vehicle.car.az.mapper.BrandMapper;
import vehicle.car.az.mapper.ModelMapper;
import vehicle.car.az.model.request.ModelRequest;
import vehicle.car.az.model.response.ModelResponse;

import java.util.List;

import static vehicle.car.az.model.enums.Status.ACTIVE;

@Service
@RequiredArgsConstructor
public class ModelService {

    public final ModelRepository modelRepository;
    public final BrandService brandService;
    public final BrandMapper brandMapper;
    public final ModelMapper modelMapper;

    @Transactional
    public ModelResponse createModel(ModelRequest request) {
        return modelMapper.toResponse(modelRepository.save(
                ModelEntity.builder()
                .name(request.getName())
                .brand(brandMapper.toEntity(brandService.getById(request.getBrand())))
                .status(ACTIVE)
                .build()));
    }

    @Transactional(readOnly = true)
    public ModelEntity getById(Long id){
        return modelRepository.findById(id).orElseThrow(()-> new RuntimeException("model not found"));
    }

    @Transactional(readOnly = true)
    public List<ModelResponse> findAll(){
        return modelMapper.toResponse(modelRepository.findAll());
    }
}
