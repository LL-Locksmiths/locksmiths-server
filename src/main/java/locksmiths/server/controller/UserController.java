package locksmiths.server.controller;

import locksmiths.server.dto.UserRegisterDTO;
import locksmiths.server.repository.UserRepository;
import locksmiths.server.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {
    @Autowired
    private UserRepository repository;
    @Autowired
    private UserService service;

    @PostMapping("/register")
    private String registerUser(@RequestBody UserRegisterDTO body){


        return "";
    }
}
