package examen.vidaLaboralreal.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import examen.vidaLaboralreal.Service.PersonaService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;




@Controller
@RequestMapping("persona/")
public class WebController {

    private PersonaService personaService;

    public WebController(PersonaService personaService) {
        this.personaService = personaService;
    }

    @GetMapping("home")
    public String getMethodName(@RequestParam String param) {
        return ("index");
    }
    

    
}
