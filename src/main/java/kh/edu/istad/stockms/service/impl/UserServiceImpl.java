package kh.edu.istad.stockms.service.impl;

import kh.edu.istad.stockms.dto.UserUpdateRequest;
import kh.edu.istad.stockms.dto.UserCreateRequest;
import kh.edu.istad.stockms.dto.UserResponse;
import kh.edu.istad.stockms.mapper.UserMapper;
import kh.edu.istad.stockms.model.User;
import kh.edu.istad.stockms.repository.UserRepository;
import kh.edu.istad.stockms.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public UserResponse create(UserCreateRequest createUserRequest) {
        // validate username
        userRepository.findByUsername(createUserRequest.username())
                .ifPresent(user -> {
                    throw new ResponseStatusException(HttpStatus.CONFLICT, "Username already exists");
                });

        User user = userMapper.mapUserCreateRequestToUser(createUserRequest);
        user.setActive(true);
        User savedUser = userRepository.save(user);
        return userMapper.toUserResponse(savedUser);
    }

    @Override
    public UserResponse updateById(UUID id, UserUpdateRequest updateUserRequest) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        user.setName(updateUserRequest.name());
        user.setActive(updateUserRequest.isActive());
        return userMapper.toUserResponse(userRepository.save(user));
    }

    @Override
    public Page<UserResponse> getAllWithPaging(int pageNumber, int pageSize) {
        Pageable pageable = PageRequest.of(pageNumber, pageSize);
        return userRepository.findAll(pageable).map(userMapper::toUserResponse);
    }

    @Override
    public List<UserResponse> getAll(){
        return userRepository.findAll()
                .stream()
                .map(userMapper::toUserResponse)
                .toList();
    }

    @Override
    public UserResponse getById(UUID id){
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        return userMapper.toUserResponse(user);
    }

    @Override
    public void deleteById(UUID id) {
        userRepository.deleteById(id);
    }
}
