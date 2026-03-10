package vehicle.car.az.mapper;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import vehicle.car.az.dao.entity.CarsPhotosEntity;
import vehicle.car.az.dao.entity.ModelEntity;
import vehicle.car.az.dao.entity.UserEntity;
import vehicle.car.az.dao.entity.UsersCarEntity;
import vehicle.car.az.model.request.CarRequest;
import vehicle.car.az.model.response.UserCarResponse;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Component
public class UserCarMapper {

    public UsersCarEntity toEntity(CarRequest carRequest, List<String> urls) {

        UsersCarEntity userCarEntity = new UsersCarEntity();
        userCarEntity.setStatus(carRequest.getStatus());
        userCarEntity.setPrice(carRequest.getPrice());

        List<CarsPhotosEntity> list = new ArrayList<>();
        for (String url : urls) {
            CarsPhotosEntity photo = new CarsPhotosEntity();
            photo.setPhotoUrl(url);
            photo.setCar(userCarEntity);
            list.add(photo);
        }
        userCarEntity.setPhotos(list);
        return userCarEntity;
    }


    public UserCarResponse toResponse(UsersCarEntity entity) {
        if (entity == null) return null;

        UserCarResponse response = new UserCarResponse();
        response.setId(entity.getId());
        response.setPrice(entity.getPrice());
        response.setStatus(entity.getStatus());
        response.setModelId(entity.getModel().getId());
        response.setModelName(entity.getModel().getName());
        response.setUsersId(entity.getUsers().getId());
        response.setBrandId(entity.getModel().getBrand().getId());
        response.setBrandName(entity.getModel().getBrand().getName());

        if (entity.getPhotos() != null) {
            List<String> urls = entity.getPhotos()
                    .stream()
                    .map(CarsPhotosEntity::getPhotoUrl)
                    .toList();

            response.setPhotoUrls(urls);
        }

        return response;
    }

    public UsersCarEntity fromResponse(UserCarResponse response) {
        if (response == null) return null;

        UsersCarEntity entity = new UsersCarEntity();
        entity.setId(response.getId());
        entity.setPrice(response.getPrice());
        entity.setStatus(response.getStatus());

        ModelEntity model = new ModelEntity();
        model.setId(response.getModelId());
        entity.setModel(model);

        UserEntity user = new UserEntity();
        user.setId(response.getUsersId());
        entity.setUsers(user);

        return entity;
    }

    public List<UserCarResponse> toResponse(List<UsersCarEntity> entities) {
        return entities.stream().map(this::toResponse).toList();
    }
}
