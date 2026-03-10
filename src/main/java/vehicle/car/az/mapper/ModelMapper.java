package vehicle.car.az.mapper;

import org.springframework.stereotype.Component;
import vehicle.car.az.dao.entity.BrandEntity;
import vehicle.car.az.dao.entity.ModelEntity;
import vehicle.car.az.model.request.ModelRequest;
import vehicle.car.az.model.response.ModelResponse;

import java.util.List;

@Component
public class ModelMapper {

    public ModelEntity toEntity(ModelRequest request) {
        if (request == null) return null;

        ModelEntity entity = new ModelEntity();
        entity.setName(request.getName());
        entity.setStatus(request.getStatus());

        BrandEntity brand = new BrandEntity();
        brand.setId(request.getBrand());
        entity.setBrand(brand);

        return entity;
    }

    public ModelResponse toResponse(ModelEntity entity) {
        if (entity == null) return null;

        ModelResponse response = new ModelResponse();
        response.setId(entity.getId());
        response.setName(entity.getName());
        response.setStatus(entity.getStatus());
        response.setBrand(entity.getBrand().getId());
        return response;
    }

    public ModelEntity toEntity(ModelResponse response) {
        if (response == null) return null;

        ModelEntity entity = new ModelEntity();
        entity.setId(response.getId());
        entity.setName(response.getName());
        entity.setStatus(response.getStatus());

        BrandEntity b = new BrandEntity();
        b.setId(response.getBrand());
        entity.setBrand(b);

        return entity;
    }

    public List<ModelResponse> toResponse(List<ModelEntity> entities) {
        return entities.stream().map(this::toResponse).toList();
    }
}

