package hothaiphong.hothaiphong.controller;

import hothaiphong.hothaiphong.service.BlogService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final BlogService blogService;

    public HomeController(BlogService blogService) {
        this.blogService = blogService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("recentPosts", blogService.getRecentPosts(3));
        model.addAttribute("totalPosts", blogService.getTotalPosts());
        return "home";
    }

    @GetMapping("/about")
    public String about() {
        return "about";
    }

    @GetMapping("/resume")
    public String resume(Model model) {
        model.addAttribute("certifications", blogService.getAllCertifications());
        return "resume";
    }

    @GetMapping("/blog")
    public String blog(Model model) {
        model.addAttribute("posts", blogService.getAllPosts());
        return "blog";
    }

    @GetMapping("/contact")
    public String contact() {
        return "contact";
    }
}
