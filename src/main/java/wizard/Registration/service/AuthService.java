package wizard.Registration.service;

import wizard.Registration.model.User;
import wizard.Registration.repository.RolesRepository;
import wizard.Registration.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RolesRepository rolesRepository;

    @Autowired
    private JwtService jwtService;

    // Signup - Register a new user (role=1 by default)
    public Object signup(User U) {
        Map<String, Object> response = new HashMap<>();
        try {
            Object id = userRepository.checkByEmail(U.getEmail());
            if (id != null) {
                response.put("code", 501);
                response.put("message", "Email ID already registered");
            } else {
                U.setRole(1);    // Default role = 1 (User/Student)
                U.setStatus(1);  // Active
                userRepository.save(U);

                response.put("code", 200);
                response.put("message", "User Registered successfully");
            }
        } catch (Exception e) {
            response.put("code", 500);
            response.put("message", e.getMessage());
        }
        return response;
    }

    // Signin - Authenticate user
    public Object signin(Map<String, Object> data) {
        Map<String, Object> response = new HashMap<>();
        try {
            User U = (User) userRepository.validateCredentials(
                    data.get("username").toString(),
                    data.get("password").toString()
            );

            if (U != null) {
                response.put("code", 200);
                response.put("jwt", jwtService.generateJWT(data.get("username"), U.getRole(), U.getId()));
            } else {
                response.put("code", 404);
                response.put("message", "Invalid Credentials");
            }
        } catch (Exception e) {
            response.put("code", 500);
            response.put("message", e.getMessage());
        }
        return response;
    }

    // Get user info (fullname + menu list based on role)
    public Object uinfo(String token) {
        Map<String, Object> response = new HashMap<>();
        try {
            Map<String, Object> payload = jwtService.validateJWT(token);
            String email = (String) payload.get("username");
            User U = (User) userRepository.findByEmail(email);

            List<Object> menulist = userRepository.getMenus(Long.valueOf(U.getRole()));

            response.put("code", 200);
            response.put("fullname", U.getFullname());
            response.put("menulist", menulist);

        } catch (Exception e) {
            response.put("code", 500);
            response.put("message", e.getMessage());
        }
        return response;
    }

    // Get user profile
    public Object getProfile(String token) {
        Map<String, Object> response = new HashMap<>();
        try {
            Map<String, Object> payload = jwtService.validateJWT(token);
            String email = (String) payload.get("username");
            Object user = userRepository.getProfile(email);

            response.put("code", 200);
            response.put("user", user);

        } catch (Exception e) {
            response.put("code", 500);
            response.put("message", e.getMessage());
        }
        return response;
    }

    // Get all users (paginated)
    public Object getAllUsers(int page, int size, String token) {
        Map<String, Object> response = new HashMap<>();
        try {
            jwtService.validateJWT(token);

            Pageable pageable = PageRequest.of(page - 1, size, Sort.by("id").ascending());
            Page<User> users = userRepository.findAll(pageable);

            response.put("code", 200);
            response.put("page", page);
            response.put("size", size);
            response.put("totalpages", users.getTotalPages());
            response.put("users", users.getContent());
            response.put("roles", rolesRepository.findAll());

        } catch (Exception e) {
            response.put("code", 500);
            response.put("message", e.getMessage());
        }
        return response;
    }

    // Get single user by ID
    public Object getUser(Long id, String token) {
        Map<String, Object> response = new HashMap<>();
        try {
            jwtService.validateJWT(token);
            var optionalUser = userRepository.findById(id);
            if (optionalUser.isPresent()) {
                response.put("code", 200);
                response.put("user", optionalUser.get());
            } else {
                response.put("code", 404);
                response.put("message", "User not found");
            }
        } catch (Exception e) {
            response.put("code", 500);
            response.put("message", e.getMessage());
        }
        return response;
    }

    // Save new user (from admin panel)
    public Object saveUser(User U, String token) {
        Map<String, Object> response = new HashMap<>();
        try {
            jwtService.validateJWT(token);
            Object id = userRepository.checkByEmail(U.getEmail());
            if (id != null) {
                response.put("code", 501);
                response.put("message", "Email ID already registered");
            } else {
                U.setStatus(1);
                userRepository.save(U);
                response.put("code", 200);
                response.put("message", "User saved successfully");
            }
        } catch (Exception e) {
            response.put("code", 500);
            response.put("message", e.getMessage());
        }
        return response;
    }

    // Update existing user
    public Object updateUser(Long id, User U, String token) {
        Map<String, Object> response = new HashMap<>();
        try {
            jwtService.validateJWT(token);
            var optionalUser = userRepository.findById(id);
            if (optionalUser.isEmpty()) {
                response.put("code", 404);
                response.put("message", "User not found");
            } else {
                User existing = optionalUser.get();
                existing.setFullname(U.getFullname());
                existing.setPhone(U.getPhone());
                existing.setEmail(U.getEmail());
                existing.setPassword(U.getPassword());
                existing.setRole(U.getRole());
                existing.setStatus(U.getStatus());
                userRepository.save(existing);
                response.put("code", 200);
                response.put("message", "User updated successfully");
            }
        } catch (Exception e) {
            response.put("code", 500);
            response.put("message", e.getMessage());
        }
        return response;
    }

    // Delete user
    public Object deleteUser(Long id, String token) {
        Map<String, Object> response = new HashMap<>();
        try {
            jwtService.validateJWT(token);
            userRepository.deleteById(id);
            response.put("code", 200);
            response.put("message", "User deleted successfully");
        } catch (Exception e) {
            response.put("code", 500);
            response.put("message", e.getMessage());
        }
        return response;
    }

    // Search user by name or email
    public Object searchUser(String key, String token) {
        Map<String, Object> response = new HashMap<>();
        try {
            List<Object> users = userRepository.searchUser(key);
            response.put("code", 200);
            response.put("users", users);
        } catch (Exception e) {
            response.put("code", 500);
            response.put("message", e.getMessage());
        }
        return response;
    }
}
