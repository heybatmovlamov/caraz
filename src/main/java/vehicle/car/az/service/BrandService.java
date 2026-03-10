package vehicle.car.az.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vehicle.car.az.dao.repository.BrandRepository;
import vehicle.car.az.mapper.BrandMapper;
import vehicle.car.az.model.request.BrandRequest;
import vehicle.car.az.model.response.BrandResponse;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BrandService {

    private final BrandRepository brandRepository;
    private final BrandMapper mapper;

    @Transactional
    public BrandResponse create(BrandRequest request){
       return mapper.toResponse(brandRepository.save(mapper.toEntity(request)));
    }

    @Transactional(readOnly = true)
    public List<BrandResponse> getAll(){
        return mapper.toResponse(brandRepository.findAll());
    }

    @Transactional(readOnly = true)
    public BrandResponse getById(Long id){
        return mapper.toResponse(brandRepository.findById(id).orElseThrow(()-> new RuntimeException("Brand not found!")));
    }
}
