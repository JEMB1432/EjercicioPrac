package com.example.demo.Controller;

import com.example.demo.DTOs.UserDTO;
import com.example.demo.Model.User;
import com.example.demo.Service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Controller
@RequestMapping("/user")
@CrossOrigin("*")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<?> getAllUsers() {
        Map<String, Object> response = new HashMap<>();
        try {
            List<User> users = userService.getUsers();
            response.put("success", true);
            response.put("users", users);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Error al obtener los usuarios");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getUser(@PathVariable Integer id) {
        Map<String, Object> response = new HashMap<>();
        try {
            Optional<User> user = userService.getUser(id);
            if (user.isPresent()) {
                response.put("success", true);
                response.put("user", user.get());
                return ResponseEntity.ok(response);
            }else  {
                response.put("success", false);
                response.put("message", "Usuario no encontrado");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            }
        } catch (Exception e){
            response.put("success", false);
            response.put("message", "Error al obtener el usuario");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PostMapping
    public ResponseEntity<?> addUser(@RequestBody UserDTO userDTO) {
        Map<String, Object> response = new HashMap<>();
        try{
            User u = userService.save(userDTO);
            if (u != null) {
                response.put("success", true);
                response.put("user", u);
                return ResponseEntity.status(HttpStatus.CREATED).body(response);
            } else {
                response.put("success", false);
                response.put("message", "No se pudo registrar el usuario");
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
            }
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Error al crear el usuario");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateUser( @PathVariable Integer id, @RequestBody UserDTO userDTO) {
        Map<String, Object> response = new HashMap<>();
        try {
            Optional<User> user = userService.update(id, userDTO);
            if (user.isPresent()) {
                response.put("success", true);
                response.put("user", user.get());
                return ResponseEntity.status(HttpStatus.OK).body(response);
            } else  {
                response.put("success", false);
                response.put("message", "No se pudo actualizar el usuario");
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
            }
        } catch (Exception e){
            response.put("success", false);
            response.put("message", "Error al actualizar el usuario");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Integer id) {
        Map<String, Object> response = new HashMap<>();

        try {
            Optional<User> user = userService.delete(id);
            if (user.isPresent()) {
                response.put("success", true);
                response.put("user", user.get());
                return ResponseEntity.status(HttpStatus.OK).body(response);
            } else   {
                response.put("success", false);
                response.put("message", "No se pudo eliminar el usuario");
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
            }
        } catch (Exception e){
          response.put("success", false);
          response.put("message", "Error al eliminar el usuario");
          return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
}
