package wizard.Registration.controller;

import wizard.Registration.model.User;
import wizard.Registration.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/authservice")
@CrossOrigin
public class AuthController {

    @Autowired
    private AuthService authService;

    // POST /user/signup
    @PostMapping("/signup")
    public Object signup(@RequestBody User U) {
        return authService.signup(U);
    }

    // POST /user/signin
    @PostMapping("/signin")
    public Object signin(@RequestBody Map<String, Object> data) {
        return authService.signin(data);
    }

    // GET /user/uinfo
    @GetMapping("/uinfo")
    public Object uinfo(@RequestHeader("Token") String token) {
        return authService.uinfo(token);
    }

    // GET /user/profile
    @GetMapping("/profile")
    public Object getProfile(@RequestHeader("Token") String token) {
        return authService.getProfile(token);
    }

    // GET /user/getallusers/{PAGE}/{SIZE}
    @GetMapping("/getallusers/{PAGE}/{SIZE}")
    public Object getAllUsers(@PathVariable("PAGE") int page, @PathVariable("SIZE") int size, @RequestHeader String Token) {
        return authService.getAllUsers(page, size, Token);
    }

    // GET /user/getuser/{ID}
    @GetMapping("/getuser/{ID}")
    public Object getUser(@PathVariable("ID") Long id, @RequestHeader("Token") String token) {
        return authService.getUser(id, token);
    }

    // POST /user/saveuser
    @PostMapping("/saveuser")
    public Object saveUser(@RequestBody User U, @RequestHeader("Token") String token) {
        return authService.saveUser(U, token);
    }

    // PUT /user/updateuser/{ID}
    @PutMapping("/updateuser/{ID}")
    public Object updateUser(@PathVariable("ID") Long id, @RequestBody User U, @RequestHeader("Token") String token) {
        return authService.updateUser(id, U, token);
    }

    // DELETE /user/deleteuser/{ID}
    @DeleteMapping("/deleteuser/{ID}")
    public Object deleteUser(@PathVariable("ID") Long id, @RequestHeader("Token") String token) {
        return authService.deleteUser(id, token);
    }

    // GET /authservice/searchuser/{KEY}
    @GetMapping("/searchuser/{KEY}")
    public Object searchUser(@PathVariable("KEY") String key, @RequestHeader("Token") String token) {
        return authService.searchUser(key, token);
    }
}
