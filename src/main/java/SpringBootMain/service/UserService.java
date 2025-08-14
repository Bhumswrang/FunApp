package SpringBootMain.service;

import SpringBootMain.model.*;
import SpringBootMain.model.user.User;
import SpringBootMain.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public UserResponse registerUser(UserRegistrationRequest request) {
        log.debug("Registering new user: {}", request.getUsername());

        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("Username already exists: " + request.getUsername());
        }
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists: " + request.getEmail());
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setEmail(request.getEmail());
        user.setRole("ROLE_USER");
        user.setActive(true);
        user.setCreatedAt(LocalDateTime.now(ZoneOffset.UTC));
        user.setCreatedBy("system");

        User savedUser = userRepository.save(user);
        return convertToUserResponse(savedUser);
    }

    @Transactional
    public List<UserResponse> createUsers(List<UserCreationRequest> requests) {
        return requests.stream()
                .map(request -> {
                    User user = new User();
                    user.setUsername(request.getUsername());
                    user.setPassword(passwordEncoder.encode(request.getPassword()));
                    user.setEmail(request.getEmail());
                    user.setRole(request.getRole().getValue());
                    user.setActive(true);
                    user.setCreatedAt(LocalDateTime.now(ZoneOffset.UTC));
                    user.setCreatedBy("admin");
                    return userRepository.save(user);
                })
                .map(this::convertToUserResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public PagedUserResponse getPagedUsers(Integer page, Integer size, String sort) {
        String[] sortParams = sort.split(",");
        String sortField = sortParams[0];
        Sort.Direction direction = sortParams.length > 1 && sortParams[1].equalsIgnoreCase("asc")
                ? Sort.Direction.ASC
                : Sort.Direction.DESC;

        PageRequest pageRequest = PageRequest.of(page, size, Sort.by(direction, sortField));
        Page<User> userPage = userRepository.findAll(pageRequest);

        PagedUserResponse response = new PagedUserResponse();
        response.setContent(userPage.getContent().stream()
                .map(this::convertToUserResponse)
                .collect(Collectors.toList()));

        response.setTotalElements(userPage.getTotalElements());
        response.setTotalPages(userPage.getTotalPages());
        response.setLast(userPage.isLast());
        response.setFirst(userPage.isFirst());
        response.setEmpty(userPage.isEmpty());

        return response;
    }

    private UserResponse convertToUserResponse(User user) {
        UserResponse response = new UserResponse();
        response.setId(user.getId());
        response.setUsername(user.getUsername());
        response.setEmail(user.getEmail());
        response.setRole(user.getRole());
        response.setCreatedAt(user.getCreatedAt().atOffset(ZoneOffset.UTC));
        response.setCreatedBy(user.getCreatedBy());
        response.setActive(user.isActive());
        return response;
    }
}