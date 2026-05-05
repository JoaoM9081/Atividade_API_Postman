package teste.postman.api.controller;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/calculadora")
public class CalculadoraController {

    @GetMapping("/dividir")
    public ResponseEntity<Map<String, Object>> dividir(@RequestParam double a, @RequestParam double b) {
        if (b == 0) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("erro", "Nao e possivel dividir por zero"));
        }

        return ResponseEntity.ok(Map.of("resultado", a / b));
    }

    @GetMapping("/multiplicar")
    public Map<String, Object> multiplicar(@RequestParam double a, @RequestParam double b) {
        return Map.of("resultado", a * b);
    }
}
