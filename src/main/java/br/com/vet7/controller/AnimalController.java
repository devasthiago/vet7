package br.com.vet7.controller;

import br.com.vet7.model.Animal;
import br.com.vet7.model.Cuidado;
import br.com.vet7.model.Intercorrencia;
import br.com.vet7.repository.AnimalRepository;
import br.com.vet7.repository.CuidadoRepository;
import br.com.vet7.repository.IntercorrenciaRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/animais")
public class AnimalController {

    private final AnimalRepository repository;
    private final IntercorrenciaRepository intercorrenciaRepository;
    private final CuidadoRepository cuidadoRepository;

    public AnimalController(
            AnimalRepository repository,
            IntercorrenciaRepository intercorrenciaRepository,
            CuidadoRepository cuidadoRepository
    ) {
        this.repository = repository;
        this.intercorrenciaRepository = intercorrenciaRepository;
        this.cuidadoRepository = cuidadoRepository;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("animais", repository.findAll());
        return "animais";
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("animal", new Animal());
        return "animal-form";
    }

    @PostMapping
    public String salvar(@ModelAttribute Animal animal) {
        repository.save(animal);
        return "redirect:/animais";
    }

    @GetMapping("/{id}")
    public String detalhes(@PathVariable Long id, Model model) {
        Animal animal = repository.findById(id).orElseThrow();
        model.addAttribute("animal", animal);
        return "animal-detalhes";
    }

    @GetMapping("/{id}/intercorrencia/nova")
    public String novaIntercorrencia(@PathVariable Long id, Model model) {
        Animal animal = repository.findById(id).orElseThrow();

        Intercorrencia intercorrencia = new Intercorrencia();
        intercorrencia.setAnimal(animal);

        model.addAttribute("animal", animal);
        model.addAttribute("intercorrencia", intercorrencia);

        return "intercorrencia-form";
    }

    @PostMapping("/{id}/intercorrencia")
    public String salvarIntercorrencia(
            @PathVariable Long id,
            @ModelAttribute Intercorrencia intercorrencia
    ) {
        Animal animal = repository.findById(id).orElseThrow();

        intercorrencia.setAnimal(animal);
        intercorrenciaRepository.save(intercorrencia);

        return "redirect:/animais/" + id;
    }

    @GetMapping("/{id}/cuidado/novo")
    public String novoCuidado(@PathVariable Long id, Model model) {
        Animal animal = repository.findById(id).orElseThrow();

        Cuidado cuidado = new Cuidado();
        cuidado.setAnimal(animal);

        model.addAttribute("animal", animal);
        model.addAttribute("cuidado", cuidado);

        return "cuidado-form";
    }

    @PostMapping("/{id}/cuidado")
    public String salvarCuidado(
            @PathVariable Long id,
            @ModelAttribute Cuidado cuidado
    ) {
        Animal animal = repository.findById(id).orElseThrow();

        cuidado.setAnimal(animal);
        cuidadoRepository.save(cuidado);

        return "redirect:/animais/" + id;
    }
}