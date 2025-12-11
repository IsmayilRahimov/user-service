package az.company.userservice.service;

import az.company.userservice.entity.User;
import az.company.userservice.mapper.UserMapper;
import az.company.userservice.model.UserDto;
import az.company.userservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserDto findById(Long id) {
        log.info("Finding user by id {}", id);
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found!" + id));
        return userMapper.toDto(user);
    }
}
