package br.com.vet7.controller;

import br.com.vet7.model.Animal;
import br.com.vet7.repository.AnimalRepository;
import br.com.vet7.repository.IntercorrenciaRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class HomeController {

    private final AnimalRepository animalRepository;
    private final IntercorrenciaRepository intercorrenciaRepository;

    public HomeController(
            AnimalRepository animalRepository,
            IntercorrenciaRepository intercorrenciaRepository
    ) {
        this.animalRepository = animalRepository;
        this.intercorrenciaRepository = intercorrenciaRepository;
    }

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("totalAnimais", animalRepository.count());
        model.addAttribute("totalIntercorrencias", intercorrenciaRepository.count());
        model.addAttribute("totalAlertas", intercorrenciaRepository.count());

        List<Animal> animais = animalRepository.findAll();

        long emergencias = animais.stream()
                .filter(a -> "Emergência".equals(a.getStatus()))
                .count();

        model.addAttribute("emergencias", emergencias);
        model.addAttribute("animaisLista", animais);

        return "dashboard";
    }
}