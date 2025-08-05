package com.bway.springtest.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.DigestUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.bway.springtest.model.User;
import com.bway.springtest.service.UserService;

import jakarta.servlet.http.HttpSession;

@Controller
public class UserController {

    @Autowired
    private UserService userService;

    // Handle GET requests for login
    @GetMapping({"/", "/login"})
    public String getLogin(HttpSession session) {
        // Check if the user is already logged in
        if (session.getAttribute("activeuser") != null) {
            // Redirect to the home page based on user role
            User activeUser  = (User ) session.getAttribute("activeuser");
            if (activeUser .getRole().equalsIgnoreCase("PATIENT")) {
                return "CustomerHome"; // Redirect to Customer Home
            } else {
                return "Home"; // Redirect to Home
            }
        }
        return "Index"; // Show login form if not logged in
    }

    // Handle POST requests for login
    @PostMapping("/login")
    public String postLogin(@ModelAttribute User user, Model model, HttpSession session) {
        // Hash the password using MD5
        user.setPassword(DigestUtils.md5DigestAsHex(user.getPassword().getBytes()));
        // Attempt to log in the user
        User usr = userService.userLogin(user.getUsername(), user.getPassword());

        if (usr != null) {
            // Set the user in the session
            session.setAttribute("activeuser", usr);
            session.setMaxInactiveInterval(300); // Set session timeout to 300 seconds

            // Redirect based on user role
            if (usr.getRole().equalsIgnoreCase("PATIENT")) {
                return "CustomerHome";
            } else {
                return "Home";
            }
        }

        // If user not found, add an error message and return to login form
        model.addAttribute("message", "User  not found !!");
        return "LoginForm";
    }

    // Handle GET requests for signup
    @GetMapping("/signup")
    public String getSignup() {
        return "SignupForm";
    }

    // Handle POST requests for signup
    @PostMapping("/signup")
    public String postSignup(@ModelAttribute User u) {
        // Hash the password using MD5
        u.setPassword(DigestUtils.md5DigestAsHex(u.getPassword().getBytes()));
        // Save the new user
        userService.userSingup(u);
        return "LoginForm"; // Redirect to login form after signup
    }

    // Handle GET requests for logout
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        // Invalidate the session
        session.invalidate();
        return "LoginForm"; // Redirect to login form after logout
    }

    // Handle GET requests for user profile
    @GetMapping("/profile")
    private String getProfile() {
        return "Profile"; // Return the profile view
    }
}