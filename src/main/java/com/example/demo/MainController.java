package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@Controller
public class MainController {

    static Map<String, String> users = new HashMap<>();

    static {
        users.put("admin", "1234");
    }

    // ===== TEMPLATE =====
    public String page(String title, String body) {
        return "<html><head>" +
                "<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css' rel='stylesheet'>" +
                "<title>" + title + "</title></head>" +
                "<body class='bg-light d-flex justify-content-center align-items-center vh-100'>" +
                "<div class='card p-4 shadow' style='width:350px'>" +
                body +
                "</div></body></html>";
    }

    // ===== LOGIN PAGE =====
    @GetMapping("/")
    @ResponseBody
    public String login(@RequestParam(required = false) String error) {
        return page("Login",
                "<h3>Login</h3>" +
                        "<form method='post' action='/login'>" +
                        "<input class='form-control mb-2' name='username'>" +
                        "<input class='form-control mb-2' type='password' name='password'>" +
                        "<button class='btn btn-primary w-100'>Login</button>" +
                        "</form>" +
                        (error != null ? "<p class='text-danger'>" + error + "</p>" : "") +
                        "<a href='/register'>Register</a>"
        );
    }

    // ===== LOGIN PROCESS =====
    @PostMapping("/login")
    public String doLogin(String username, String password) {
        if (users.containsKey(username) && users.get(username).equals(password)) {
            return "redirect:/dashboard?user=" + username;
        }
        return "redirect:/?error=Invalid login";
    }

    // ===== REGISTER PAGE =====
    @GetMapping("/register")
    @ResponseBody
    public String register(@RequestParam(required = false) String error) {
        return page("Register",
                "<h3>Register</h3>" +
                        "<form method='post' action='/register'>" +
                        "<input class='form-control mb-2' name='username'>" +
                        "<input class='form-control mb-2' type='password' name='password'>" +
                        "<button class='btn btn-success w-100'>Register</button>" +
                        "</form>" +
                        (error != null ? "<p class='text-danger'>" + error + "</p>" : "") +
                        "<a href='/'>Back</a>"
        );
    }

    // ===== REGISTER PROCESS =====
    @PostMapping("/register")
    public String doRegister(String username, String password) {
        if (users.containsKey(username)) {
            return "redirect:/register?error=User exists";
        }
        users.put(username, password);
        return "redirect:/";
    }

    // ===== DASHBOARD =====
    @GetMapping("/dashboard")
    @ResponseBody
    public String dashboard(String user) {
        return page("Dashboard",
                "<h3>Welcome " + user + "</h3>" +
                        "<a class='btn btn-info w-100 mb-2' href='/users'>View Users</a>" +
                        "<a class='btn btn-danger w-100' href='/'>Logout</a>"
        );
    }

    // ===== USERS =====
    @GetMapping("/users")
    @ResponseBody
    public String users() {
        StringBuilder list = new StringBuilder("<h4>Users</h4><ul class='list-group'>");

        for (String u : users.keySet()) {
            list.append("<li class='list-group-item'>").append(u).append("</li>");
        }

        list.append("</ul><a class='btn btn-secondary mt-2' href='/'>Back</a>");

        return page("Users", list.toString());
    }
}