package vehicle.car.az.mapper;

import org.springframework.stereotype.Component;
import vehicle.car.az.dao.entity.BrandEntity;
import vehicle.car.az.model.request.BrandRequest;
import vehicle.car.az.model.response.BrandResponse;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class BrandMapper {

    public BrandEntity toEntity(BrandRequest request) {
        if (request == null) return null;
        BrandEntity entity = new BrandEntity();
        entity.setName(request.getName());
        entity.setStatus(request.getStatus());
        return entity;
    }

    public BrandEntity toEntity(BrandResponse response) {
        if (response == null) return null;

        BrandEntity entity = new BrandEntity();
        entity.setId(response.getId());
        entity.setName(response.getName());
        entity.setStatus(response.getStatus());
        return entity;
    }

    public BrandResponse toResponse(BrandEntity entity) {
        if (entity == null) return null;

        BrandResponse response = new BrandResponse();
        response.setId(entity.getId());
        response.setName(entity.getName());
        response.setStatus(entity.getStatus());
        return response;
    }

    public List<BrandResponse> toResponse(List<BrandEntity> entities) {
        if (entities == null) return null;

        return entities.stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }
}
