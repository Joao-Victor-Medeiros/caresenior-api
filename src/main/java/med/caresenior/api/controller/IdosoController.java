package med.caresenior.api.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/medicos")
public class IdosoController {
    @PostMapping
    public void cadastrar(@RequestBody String json) {
        System.out.println(json);
    }

}

