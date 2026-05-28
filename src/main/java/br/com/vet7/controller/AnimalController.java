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

import java.util.Map;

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
        model.addAttribute("animais", DemoData.horses());
        model.addAttribute("active", "buscar");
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

    @GetMapping("/{id}/editar")
    public String editar(@PathVariable String id, Model model) {
        model.addAttribute("animal", DemoData.horseById(id));
        return "animal-editar";
    }

    @PostMapping("/{id}/editar")
    public String atualizar(
            @PathVariable String id,
            @RequestParam Map<String, String> values
    ) {
        DemoData.updateHorse(id, values);
        return "redirect:/animais";
    }

    @PostMapping("/{id}/remover")
    public String remover(@PathVariable String id) {
        DemoData.removeHorse(id);
        return "redirect:/animais";
    }

    @GetMapping("/{id}")
    public String detalhes(@PathVariable String id, Model model) {
        model.addAttribute("animal", DemoData.horseById(id));
        model.addAttribute("historico", DemoData.history());
        model.addAttribute("alertas", DemoData.alerts());
        model.addAttribute("active", "buscar");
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
