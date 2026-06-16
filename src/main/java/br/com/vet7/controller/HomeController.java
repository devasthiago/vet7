package br.com.vet7.controller;

import br.com.vet7.model.Animal;
import br.com.vet7.model.Atendimento;
import br.com.vet7.model.Cuidado;
import br.com.vet7.model.Mensagem;
import br.com.vet7.repository.AnimalRepository;
import br.com.vet7.repository.AtendimentoRepository;
import br.com.vet7.repository.CuidadoRepository;
import br.com.vet7.repository.IntercorrenciaRepository;
import br.com.vet7.repository.MensagemRepository;
import br.com.vet7.repository.UsuarioRepository;
import br.com.vet7.service.AlertaPreventivoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.LinkedHashMap;
import java.util.Map;

@Controller
public class HomeController {

    private final AnimalRepository animalRepository;
    private final IntercorrenciaRepository intercorrenciaRepository;
    private final CuidadoRepository cuidadoRepository;
    private final AtendimentoRepository atendimentoRepository;
    private final MensagemRepository mensagemRepository;
    private final AlertaPreventivoService alertaPreventivoService;
    private final UsuarioRepository usuarioRepository;

    public HomeController(
            AnimalRepository animalRepository,
            IntercorrenciaRepository intercorrenciaRepository,
            CuidadoRepository cuidadoRepository,
            AtendimentoRepository atendimentoRepository,
            MensagemRepository mensagemRepository,
            AlertaPreventivoService alertaPreventivoService,
            UsuarioRepository usuarioRepository
    ) {
        this.animalRepository = animalRepository;
        this.intercorrenciaRepository = intercorrenciaRepository;
        this.cuidadoRepository = cuidadoRepository;
        this.atendimentoRepository = atendimentoRepository;
        this.mensagemRepository = mensagemRepository;
        this.alertaPreventivoService = alertaPreventivoService;
        this.usuarioRepository = usuarioRepository;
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
        model.addAttribute("agenda", cuidadoRepository.findByConcluidoFalseOrderByDataPrevistaAsc());
        return "agenda";
    }

    @GetMapping("/agenda/{id}")
    public String detalheAgenda(@PathVariable Long id, Model model) {
        addDemoModel(model, "agenda");
        Cuidado evento = cuidadoRepository.findById(id).orElse(null);
        if (evento == null) {
            return "redirect:/agenda";
        }
        model.addAttribute("evento", evento);
        model.addAttribute("classificacao", alertaPreventivoService.classificar(evento));
        return "agenda-detalhes";
    }

    @GetMapping("/atendimento")
    public String atendimento(@RequestParam(required = false) Long animalId, Model model) {
        addDemoModel(model, "atendimento");
        model.addAttribute("atendimento", new Atendimento());
        model.addAttribute("animais", animalRepository.findAll());
        model.addAttribute("atendimentos", atendimentoRepository.findTop5ByOrderByCriadoEmDesc());
        model.addAttribute("animalSelecionadoId", animalId);
        return "atendimento";
    }

    @PostMapping("/atendimento")
    public String salvarAtendimento(@ModelAttribute Atendimento atendimento, @RequestParam Long animalId) {
        Animal animal = animalRepository.findById(animalId).orElseThrow();
        atendimento.setAnimal(animal);
        atendimento.setProfissional(valorOuPadrao(atendimento.getProfissional(), "Dr. Belmondo Rodrigues"));
        atendimento.setLocalIncidente(valorOuPadrao(atendimento.getLocalIncidente(), localPadrao(animal)));
        atendimento.setEstimativaChegada(valorOuPadrao(atendimento.getEstimativaChegada(), estimativaPadrao(atendimento.getPrioridade())));
        atendimentoRepository.save(atendimento);

        Cuidado cuidado = new Cuidado();
        cuidado.setAnimal(animal);
        cuidado.setTipo(atendimento.getTipo());
        cuidado.setDataPrevista(atendimento.getDataDesejada());
        cuidado.setHoraPrevista(atendimento.getHoraDesejada());
        cuidado.setResponsavel(atendimento.getProfissional());
        cuidado.setLocalAtendimento(atendimento.getLocalIncidente());
        cuidado.setEstimativaChegada(atendimento.getEstimativaChegada());
        cuidado.setStatusConfirmacao("Aguardando confirmação da equipe responsável");
        cuidado.setObservacao(atendimento.getSinaisClinicos());
        cuidadoRepository.save(cuidado);

        Mensagem mensagem = new Mensagem();
        mensagem.setAnimal(animal);
        mensagem.setRemetente("VET7");
        mensagem.setDestinatario(atendimento.getProfissional());
        mensagem.setAssunto("Novo atendimento: " + atendimento.getTipo());
        mensagem.setTexto("Animal: " + animal.getNome()
                + ". Prioridade: " + atendimento.getPrioridade()
                + ". Local: " + atendimento.getLocalIncidente()
                + ". Estimativa de chegada: " + atendimento.getEstimativaChegada()
                + ". Sinais/observações: " + atendimento.getSinaisClinicos());
        mensagem.setTipo("Atendimento");
        mensagemRepository.save(mensagem);

        return "redirect:/mensagens";
    }

    @GetMapping("/mensagens")
    public String mensagens(
            @RequestParam(required = false) String animal,
            @RequestParam(required = false) String servico,
            @RequestParam(required = false) String quantidade,
            @RequestParam(required = false) String valor,
            @RequestParam(required = false) String comprador,
            Model model
    ) {
        addDemoModel(model, "mensagens");
        if (animal != null && servico != null && quantidade != null && valor != null) {
            String nomeComprador = comprador == null || comprador.isBlank() ? "Rafael Andrade" : comprador;
            model.addAttribute("novaProposta", map(
                    "nome", "Nova proposta enviada",
                    "texto", "Comprador: " + nomeComprador + ". Animal: " + animal + ". Servico: " + servico + ". Quantidade: " + quantidade + ". Valor proposto por unidade: R$ " + valor + ". Total estimado: " + quantidade + "x R$ " + valor + ".",
                    "hora", "Agora",
                    "foto", "/img/horse-dash-v2.jpg",
                    "proposta", "true"
            ));
        }
        model.addAttribute("mensagens", mensagemRepository.findAllByOrderByCriadaEmDesc());
        model.addAttribute("usuarios", usuarioRepository.findByAtivoTrueOrderByPerfilAscNomeAsc());
        return "mensagens";
    }

    private void addDemoModel(Model model, String active) {
        model.addAttribute("totalAnimais", animalRepository.count());
        model.addAttribute("totalIntercorrencias", intercorrenciaRepository.count());
        model.addAttribute("totalAlertas", alertaPreventivoService.totalAlertasAtivos());
        model.addAttribute("totalAtendimentos", atendimentoRepository.countByStatus("Solicitado"));
        model.addAttribute("animais", animalRepository.findAll());
        model.addAttribute("alertas", alertaPreventivoService.alertasAtivos().stream().limit(5).toList());
        model.addAttribute("alertaService", alertaPreventivoService);
        model.addAttribute("intercorrenciasRecentes", intercorrenciaRepository.findTop5ByOrderByDataRegistroDesc());
        model.addAttribute("mensagensRecentes", mensagemRepository.findTop5ByOrderByCriadaEmDesc());
        model.addAttribute("active", active);
    }

    private Map<String, String> map(String... values) {
        Map<String, String> data = new LinkedHashMap<>();
        for (int i = 0; i < values.length; i += 2) {
            data.put(values[i], values[i + 1]);
        }
        return data;
    }

    private boolean isEmergencia(String prioridade) {
        return prioridade != null && prioridade.toLowerCase().contains("emerg");
    }

    private String estimativaPadrao(String prioridade) {
        if (isEmergencia(prioridade)) {
            return "15 a 25 minutos";
        }

        if (prioridade != null && prioridade.toLowerCase().contains("urgent")) {
            return "30 a 45 minutos";
        }

        return "A definir pela equipe";
    }

    private String localPadrao(Animal animal) {
        String propriedade = valorOuPadrao(animal.getPropriedade(), "Propriedade não informada");
        String cidade = valorOuPadrao(animal.getCidade(), "cidade não informada");
        return propriedade + " - " + cidade;
    }

    private String valorOuPadrao(String valor, String padrao) {
        return valor == null || valor.isBlank() ? padrao : valor;
    }
}
