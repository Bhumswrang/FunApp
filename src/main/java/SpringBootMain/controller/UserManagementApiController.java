package SpringBootMain.controller;

import SpringBootMain.api.UserManagementApi;
import SpringBootMain.model.PagedUserResponse;
import SpringBootMain.model.UserCreationRequest;
import SpringBootMain.model.UserRegistrationRequest;
import SpringBootMain.model.UserResponse;
import SpringBootMain.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
public class UserManagementApiController implements UserManagementApi {

    private final UserService userService;

    @Override
    public ResponseEntity<List<UserResponse>> _addUsers(List<UserCreationRequest> userCreationRequest) {
        log.info("Received bulk user creation request for {} users", userCreationRequest.size());
        try {
            List<UserResponse> createdUsers = userService.createUsers(userCreationRequest);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdUsers);
        } catch (Exception e) {
            log.error("Failed to create users in bulk: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to create users: " + e.getMessage());
        }
    }

    @Override
    public ResponseEntity<PagedUserResponse> _getAllUsers(Integer page, Integer size, String sort) {
        log.info("Fetching users with page: {}, size: {}, sort: {}", page, size, sort);
        try {
            PagedUserResponse response = userService.getPagedUsers(page, size, sort);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Failed to fetch users: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to fetch users: " + e.getMessage());
        }
    }

    @Override
    public ResponseEntity<UserResponse> _registerUser(UserRegistrationRequest userRegistrationRequest) {
        log.info("Registering new user with username: {}", userRegistrationRequest.getUsername());
        try {
            UserResponse registeredUser = userService.registerUser(userRegistrationRequest);
            return ResponseEntity.status(HttpStatus.CREATED).body(registeredUser);
        } catch (Exception e) {
            log.error("Failed to register user: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to register user: " + e.getMessage());
        }
    }
}