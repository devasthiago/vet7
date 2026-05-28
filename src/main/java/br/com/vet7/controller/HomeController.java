package br.com.vet7.controller;

import br.com.vet7.repository.AnimalRepository;
import br.com.vet7.repository.IntercorrenciaRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Map;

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
    public String index(Model model) {
        addDemoModel(model, "inicio");
        return "index";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        addDemoModel(model, "inicio");
        return "dashboard";
    }

    @GetMapping("/agenda")
    public String agenda(Model model) {
        addDemoModel(model, "agenda");
        model.addAttribute("agenda", DemoData.schedule());
        return "agenda";
    }

    @GetMapping("/atendimento")
    public String atendimento(Model model) {
        addDemoModel(model, "atendimento");
        return "atendimento";
    }

    @GetMapping("/guias")
    public String guias(Model model) {
        addDemoModel(model, "guias");
        return "guias";
    }

    @GetMapping("/alimentacao")
    public String alimentacao(Model model) {
        addDemoModel(model, "alimentacao");
        return "alimentacao";
    }

    @GetMapping("/documentos")
    public String documentos(Model model) {
        addDemoModel(model, "documentos");
        model.addAttribute("documentos", DemoData.documents());
        return "documentos";
    }

    @GetMapping("/documentos/novo")
    public String novoDocumento(Model model) {
        addDemoModel(model, "documentos");
        model.addAttribute("documento", DemoData.newDocument());
        model.addAttribute("formAction", "/documentos");
        model.addAttribute("tituloFormulario", "Novo documento");
        return "documento-form";
    }

    @PostMapping("/documentos")
    public String salvarDocumento(@RequestParam Map<String, String> values) {
        DemoData.saveDocument(values);
        return "redirect:/documentos";
    }

    @GetMapping("/documentos/{id}/editar")
    public String editarDocumento(@PathVariable String id, Model model) {
        addDemoModel(model, "documentos");
        model.addAttribute("documento", DemoData.documentById(id));
        model.addAttribute("formAction", "/documentos/" + id + "/editar");
        model.addAttribute("tituloFormulario", "Editar documento");
        return "documento-form";
    }

    @PostMapping("/documentos/{id}/editar")
    public String atualizarDocumento(
            @PathVariable String id,
            @RequestParam Map<String, String> values
    ) {
        values.put("id", id);
        DemoData.saveDocument(values);
        return "redirect:/documentos";
    }

    @PostMapping("/documentos/{id}/remover")
    public String removerDocumento(@PathVariable String id) {
        DemoData.trashDocument(id);
        return "redirect:/documentos";
    }

    @GetMapping("/documentos/lixeira")
    public String lixeiraDocumentos(Model model) {
        addDemoModel(model, "documentos");
        model.addAttribute("documentos", DemoData.trashedDocuments());
        return "documentos-lixeira";
    }

    @GetMapping("/perfil")
    public String perfil(Model model) {
        addDemoModel(model, "perfil");
        return "perfil";
    }

    @GetMapping("/suporte")
    public String suporte(Model model) {
        addDemoModel(model, "suporte");
        return "suporte";
    }

    @GetMapping("/configuracoes")
    public String configuracoes(Model model) {
        addDemoModel(model, "configuracoes");
        return "configuracoes";
    }

    @GetMapping("/borda")
    public String borda(Model model) {
        addDemoModel(model, "borda");
        model.addAttribute("sinaisBorda", DemoData.edgeSignals());
        model.addAttribute("eventosBorda", DemoData.edgeEvents());
        return "borda";
    }

    @GetMapping("/mensagens")
    public String mensagens(Model model) {
        addDemoModel(model, "mensagens");
        model.addAttribute("mensagens", DemoData.messages());
        return "mensagens";
    }

    private void addDemoModel(Model model, String active) {
        model.addAttribute("totalAnimais", Math.max(24, animalRepository.count()));
        model.addAttribute("totalIntercorrencias", Math.max(8, intercorrenciaRepository.count()));
        model.addAttribute("totalAlertas", 12);
        model.addAttribute("animais", DemoData.horses());
        model.addAttribute("alertas", DemoData.alerts());
        model.addAttribute("active", active);
    }

}
