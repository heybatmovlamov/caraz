package vehicle.car.az.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vehicle.car.az.dao.entity.UsersCarEntity;
import vehicle.car.az.dao.repository.UserCarRepository;
import vehicle.car.az.mapper.UserCarMapper;
import vehicle.car.az.model.request.CarRequest;
import vehicle.car.az.model.response.UserCarResponse;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserCarService {

    private final UserCarMapper mapper;
    private final UserCarRepository userCarRepository;
    private final UserService userService;
    private final ModelService modelService;
    private final MinioService storageService;

    @Transactional
    public UserCarResponse createCar(CarRequest request) {
        List<String> urls = request.getImages().stream().map(storageService::upload).toList();
        log.info(urls.toString());

        UsersCarEntity entity = mapper.toEntity(request, urls);

        entity.setModel(modelService.getById(request.getModel()));
        entity.setUsers(userService.getReferenceById(request.getUsers()));
        return mapper.toResponse(userCarRepository.save(entity));
    }

    @Transactional(readOnly = true)
    public List<UserCarResponse> getAll(){
        return mapper.toResponse(userCarRepository.findAll());
    }
}
