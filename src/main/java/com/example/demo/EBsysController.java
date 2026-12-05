import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;



@RestController
public class EBsysController {
            @GetMapping("/validate")
            public String validate(@RequestParam String number) {
                return "number*35";
            }
            
    
}
