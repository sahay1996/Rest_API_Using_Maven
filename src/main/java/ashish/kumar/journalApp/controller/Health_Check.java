package ashish.kumar.journalApp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Health_Check {
    @GetMapping("/health-check")
    public String gethealth(){
        return "Hello from Health-Check";
    }
}
