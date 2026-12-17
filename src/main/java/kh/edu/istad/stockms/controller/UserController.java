package kh.edu.istad.stockms.controller;

import jakarta.validation.Valid;
import kh.edu.istad.stockms.dto.UserCreateRequest;
import kh.edu.istad.stockms.dto.UserResponse;
import kh.edu.istad.stockms.dto.UserUpdateRequest;
import kh.edu.istad.stockms.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;


    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable UUID id) {
        userService.deleteById(id);
    }


    @PutMapping("/{id}")
    public UserResponse updateById(
            @PathVariable UUID id,
            @Valid @RequestBody UserUpdateRequest userUpdateRequest
    ) {
        return userService.updateById(id, userUpdateRequest);
    }


    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public UserResponse create(
            @Valid
            @RequestBody UserCreateRequest userCreateRequest) {
        return userService.create(userCreateRequest);
    }


    @GetMapping("/paging")
    public Page<UserResponse> getAllWithPaging(
            @RequestParam(required = false, defaultValue = "0") int pageNumber,
            @RequestParam(required = false, defaultValue = "25") int pageSize
    ) {
        return userService.getAllWithPaging(pageNumber, pageSize);
    }


    @GetMapping
    public List<UserResponse> getAll() {
        return userService.getAll();
    }

    @GetMapping("/{id}")
    public UserResponse getById(@PathVariable UUID id) {
        return userService.getById(id);
    }

}
