package com.welcome.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.welcome.model.AdvanceHistory;
import com.welcome.model.User;
import com.welcome.repository.AdvancePayRepo;
import com.welcome.user.service.UserService;

//@CrossOrigin(origins = "http://localhost:3000")
@RestController
public class AuthController {

    @Autowired
    UserService userService;

    @Autowired
    AdvancePayRepo advHistory;

    // ✅ LOGIN
    @GetMapping("/login")
    public String login(@RequestParam String email, @RequestParam String password) {
        return userService.login(email, password);
    }

    // ✅ SIGNUP
    @PostMapping("/signup")
    public String signup(@RequestBody User usr) {
        return userService.signup(usr);
    }

    // ✅ GET ALL USERS
    @GetMapping("/getAll")
    public List<User> getAllUser() {
        return userService.getAlluser();
    }

    // ✅ DELETE
    @DeleteMapping("/delete/{id}")
    public void deleteUserData(@PathVariable Long id) {
        userService.deleteUser(id);
    }

    // ✅ UPDATE
    @PutMapping("/update/{id}")
    public void updateUserData(@PathVariable long id, @RequestBody User usr) {
        userService.updateUser(id, usr);
    }

    // ✅ HISTORY
    @GetMapping("/{id}/history")
    public List<AdvanceHistory> getHistory(@PathVariable Long id) {
        return userService.findByUserId(id);
    }

    // ✅ HISTORY DETAILS
    @GetMapping("/{id}/history/details")
    public ResponseEntity<List<AdvanceHistory>> getUserHistory(@PathVariable Long id) {
        List<AdvanceHistory> history = advHistory.findByUserId(id);
        return ResponseEntity.ok(history);
    }
}