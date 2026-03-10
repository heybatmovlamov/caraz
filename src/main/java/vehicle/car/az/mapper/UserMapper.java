package vehicle.car.az.mapper;

import org.springframework.stereotype.Component;
import vehicle.car.az.dao.entity.UserEntity;
import vehicle.car.az.dao.entity.UsersCarEntity;
import vehicle.car.az.model.request.UserRequest;
import vehicle.car.az.model.response.UserCarResponse;
import vehicle.car.az.model.response.UserResponse;

import java.util.List;

@Component
public class UserMapper {

    public UserEntity toEntity(UserRequest request) {
        if (request == null) return null;

        UserEntity entity = new UserEntity();
        entity.setUsername(request.getUsername());
        entity.setPassword(request.getPassword());
        entity.setStatus(request.getStatus());
        return entity;
    }

    public UserResponse toResponse(UserEntity entity) {
        if (entity == null) return null;

        UserResponse response = new UserResponse();
        response.setId(entity.getId());
        response.setUsername(entity.getUsername());
        response.setStatus(entity.getStatus());
        response.setPassword(entity.getPassword());

        return response;
    }

    // ⭐ Response → Entity
    public UserEntity fromResponse(UserResponse response) {
        if (response == null) return null;

        UserEntity entity = new UserEntity();
        entity.setId(response.getId());
        entity.setUsername(response.getUsername());
        entity.setStatus(response.getStatus());
        return entity;
    }

    public List<UserResponse> toResponse(List<UserEntity> entities) {
        return entities.stream().map(this::toResponse).toList();
    }
}

