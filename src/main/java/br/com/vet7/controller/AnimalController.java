package br.com.vet7.controller;

import br.com.vet7.model.Animal;
import br.com.vet7.model.Cuidado;
import br.com.vet7.model.Intercorrencia;
import br.com.vet7.repository.AnimalRepository;
import br.com.vet7.repository.CuidadoRepository;
import br.com.vet7.repository.IntercorrenciaRepository;

import org.springframework.stereotype.Controller;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.nio.charset.StandardCharsets;
import java.util.List;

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
    public String listar(@RequestParam(required = false) String q, Model model) {
        List<Animal> animais = q == null || q.isBlank()
                ? repository.findAll()
                : repository.findByNomeContainingIgnoreCaseOrRacaContainingIgnoreCaseOrPropriedadeContainingIgnoreCase(q, q, q);
        model.addAttribute("animais", animais);
        model.addAttribute("busca", q);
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

    @GetMapping("/{id}")
    public String detalhes(@PathVariable Long id, Model model) {
        Animal animal = repository.findById(id).orElseThrow();
        model.addAttribute("animal", animal);
        model.addAttribute("historico", intercorrenciaRepository.findByAnimalIdOrderByDataRegistroDesc(id));
        model.addAttribute("cuidados", cuidadoRepository.findByAnimalIdOrderByDataPrevistaAsc(id));
        model.addAttribute("active", "buscar");
        return "animal-detalhes";
    }

    @GetMapping("/{id}/relatorio")
    public ResponseEntity<byte[]> relatorio(@PathVariable Long id) {
        Animal animal = repository.findById(id).orElseThrow();
        StringBuilder relatorio = new StringBuilder();
        relatorio.append("VET7 - Relatório clínico do equino\n\n");
        relatorio.append("Animal: ").append(animal.getNome()).append('\n');
        relatorio.append("Raça: ").append(valor(animal.getRaca())).append('\n');
        relatorio.append("Sexo: ").append(valor(animal.getSexo())).append('\n');
        relatorio.append("Registro: ").append(valor(animal.getRegistro())).append('\n');
        relatorio.append("Proprietário: ").append(valor(animal.getProprietario())).append('\n');
        relatorio.append("Propriedade: ").append(valor(animal.getPropriedade())).append('\n');
        relatorio.append("Status atual: ").append(animal.getStatus()).append("\n\n");

        relatorio.append("Cuidados preventivos\n");
        cuidadoRepository.findByAnimalIdOrderByDataPrevistaAsc(id).forEach(cuidado ->
                relatorio.append("- ")
                        .append(cuidado.getTipo())
                        .append(" | Data: ").append(cuidado.getDataPrevista())
                        .append(" | Hora: ").append(cuidado.getHoraPrevista())
                        .append(" | Local: ").append(valor(cuidado.getLocalAtendimento()))
                        .append(" | Responsável: ").append(valor(cuidado.getResponsavel()))
                        .append(" | Chegada: ").append(valor(cuidado.getEstimativaChegada()))
                        .append(" | Status: ").append(cuidado.isConcluido() ? "Concluído" : "Pendente")
                        .append(" | Observação: ").append(valor(cuidado.getObservacao()))
                        .append('\n')
        );

        relatorio.append("\nHistórico clínico\n");
        intercorrenciaRepository.findByAnimalIdOrderByDataRegistroDesc(id).forEach(intercorrencia ->
                relatorio.append("- ")
                        .append(valor(intercorrencia.getTipo()))
                        .append(" | Gravidade: ").append(valor(intercorrencia.getGravidade()))
                        .append(" | Responsável: ").append(valor(intercorrencia.getResponsavel()))
                        .append(" | Registro: ").append(intercorrencia.getDataRegistro())
                        .append(" | Observação: ").append(valor(intercorrencia.getObservacao()))
                        .append('\n')
        );

        byte[] arquivo = relatorio.toString().getBytes(StandardCharsets.UTF_8);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=relatorio-vet7-" + animal.getId() + ".txt")
                .contentType(new MediaType("text", "plain", StandardCharsets.UTF_8))
                .body(arquivo);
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
        if (cuidado.getResponsavel() == null || cuidado.getResponsavel().isBlank()) {
            cuidado.setResponsavel("Dr. Belmondo Rodrigues");
        }
        if (cuidado.getLocalAtendimento() == null || cuidado.getLocalAtendimento().isBlank()) {
            cuidado.setLocalAtendimento(valor(animal.getPropriedade()) + " - " + valor(animal.getCidade()));
        }
        if (cuidado.getEstimativaChegada() == null || cuidado.getEstimativaChegada().isBlank()) {
            cuidado.setEstimativaChegada("A definir pela equipe");
        }
        if (cuidado.getStatusConfirmacao() == null || cuidado.getStatusConfirmacao().isBlank()) {
            cuidado.setStatusConfirmacao("Aguardando confirmação da equipe responsável");
        }
        cuidadoRepository.save(cuidado);

        return "redirect:/animais/" + id;
    }

    private String valor(String valor) {
        return valor == null || valor.isBlank() ? "-" : valor;
    }
}
