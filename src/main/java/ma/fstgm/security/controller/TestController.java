package ma.fstgm.security.controller;



import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
public class TestController {

    @GetMapping("/api/admin/dashboard")
    public String adminDashboard(Authentication auth) {
        return "Bonjour Admin : " + auth.getName();
    }

    @GetMapping("/api/user/profile")
    public String userProfile(Authentication auth) {
        return "Bonjour User : " + auth.getName();
    }
}