package vehicle.car.az.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vehicle.car.az.dao.entity.UserEntity;
import vehicle.car.az.dao.repository.UserRepository;
import vehicle.car.az.mapper.UserMapper;
import vehicle.car.az.model.request.UserRequest;
import vehicle.car.az.model.response.UserResponse;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper  userMapper;

    @Transactional
    public UserResponse createUser(UserRequest userRequest) {
        return userMapper.toResponse(userRepository.save(userMapper.toEntity(userRequest)));
    }

    @Transactional(readOnly = true)
    public UserEntity getReferenceById(Long id){
        return userRepository.getReferenceById(id);
    }

    @Transactional(readOnly = true)
    public List<UserResponse> getAll(){
        return userMapper.toResponse(userRepository.findAll());
    }
}
