package kh.edu.istad.stockms.service;

import kh.edu.istad.stockms.dto.UserUpdateRequest;
import kh.edu.istad.stockms.dto.UserCreateRequest;
import kh.edu.istad.stockms.dto.UserResponse;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.UUID;

public interface UserService {

    // create new user
    UserResponse create(UserCreateRequest request);

    UserResponse updateById(UUID id, UserUpdateRequest request);

    Page<UserResponse> getAllWithPaging(int page, int pageSize);

    // LOGIC
    List<UserResponse> getAll();

    UserResponse getById(UUID id);

    void deleteById(UUID id);

}
