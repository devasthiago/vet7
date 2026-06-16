package br.com.vet7.controller;

import br.com.vet7.model.Animal;
import br.com.vet7.model.Cuidado;
import br.com.vet7.model.Intercorrencia;
import br.com.vet7.model.Mensagem;
import br.com.vet7.model.Usuario;
import br.com.vet7.repository.AnimalRepository;
import br.com.vet7.repository.CuidadoRepository;
import br.com.vet7.repository.IntercorrenciaRepository;
import br.com.vet7.repository.MensagemRepository;
import br.com.vet7.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalTime;

@Component
public class DataInitializer implements CommandLineRunner {

    private final AnimalRepository animalRepository;
    private final CuidadoRepository cuidadoRepository;
    private final IntercorrenciaRepository intercorrenciaRepository;
    private final MensagemRepository mensagemRepository;
    private final UsuarioRepository usuarioRepository;

    public DataInitializer(
            AnimalRepository animalRepository,
            CuidadoRepository cuidadoRepository,
            IntercorrenciaRepository intercorrenciaRepository,
            MensagemRepository mensagemRepository,
            UsuarioRepository usuarioRepository
    ) {
        this.animalRepository = animalRepository;
        this.cuidadoRepository = cuidadoRepository;
        this.intercorrenciaRepository = intercorrenciaRepository;
        this.mensagemRepository = mensagemRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public void run(String... args) {
        if (animalRepository.count() > 0) {
            return;
        }

        Animal dash = animal(
                "Dash For Me",
                "Quarto de Milha",
                9,
                476.0,
                "Reprodução",
                "Gunner Dun It Again",
                "Arc Custom ChicOlena",
                "Smart Chic Olena",
                "P240504",
                "Macho",
                "Alazão",
                "Puro de Origem",
                LocalDate.of(2015, 10, 10),
                "Haras São Jorge",
                "Fortaleza - CE",
                "60175175",
                "Thiago Martins",
                "/img/horse-dash-v2.jpg",
                5000.0,
                "Cobertura"
        );
        Animal gunna = animal(
                "Gunna Star",
                "Quarto de Milha",
                7,
                452.0,
                "Esporte",
                "Wimpys Little Step",
                "Miss Silver Gun",
                "Hollywood Dun It",
                "P198772",
                "Macho",
                "Baio",
                "Puro de Origem",
                LocalDate.of(2016, 12, 2),
                "Haras Santa Fé",
                "Caucaia - CE",
                "61600000",
                "Haras Santa Fé",
                "/img/horse-gunna-v2.jpg",
                3500.0,
                "Cobertura"
        );
        Animal smart = animal(
                "Smart Spook",
                "Mangalarga",
                11,
                489.0,
                "Matriz",
                "Smart Little Lena",
                "Spook Miss Blue",
                "Peppy San Badger",
                "M778201",
                "Fêmea",
                "Castanha",
                "PO",
                LocalDate.of(2013, 4, 18),
                "Haras Boa Vista",
                "Itaitinga - CE",
                "61880000",
                "Roberto Lima",
                "/img/horse-smart-v2.jpg",
                null,
                "Indisponível"
        );

        animalRepository.save(dash);
        animalRepository.save(gunna);
        animalRepository.save(smart);

        cuidadoRepository.save(cuidado(dash, "Vacinação", LocalDate.now().plusDays(2), LocalTime.of(8, 30), "Dra. Camila Rocha", "Haras São Jorge - Fortaleza - CE", "A definir pela equipe", "Influenza equina e encefalomielite."));
        cuidadoRepository.save(cuidado(dash, "Vermifugação", LocalDate.now().plusDays(9), LocalTime.of(9, 0), "Tratador", "Haras São Jorge - Fortaleza - CE", "A definir pela equipe", "Protocolo trimestral preventivo."));
        cuidadoRepository.save(cuidado(gunna, "Casqueamento", LocalDate.now(), LocalTime.of(10, 30), "João Ferrador", "Haras Santa Fé - Caucaia - CE", "30 a 45 minutos", "Ajuste antes da prova."));
        cuidadoRepository.save(cuidado(smart, "Odontologia", LocalDate.now().plusDays(12), LocalTime.of(15, 0), "Dr. Rafael Lima", "Haras Boa Vista - Itaitinga - CE", "A definir pela equipe", "Revisão de pontas dentárias."));
        cuidadoRepository.save(cuidado(dash, "Suspeita de cólica", LocalDate.now(), LocalTime.of(18, 20), "Dr. Belmondo Rodrigues", "Baia 04 - Haras São Jorge", "15 a 25 minutos", "Animal inquieto, olhando para o flanco e com sinais de dor abdominal."));

        intercorrenciaRepository.save(intercorrencia(dash, "Consulta clínica", "Leve", "Dra. Camila Rocha", "Exame físico sem alterações relevantes."));
        intercorrenciaRepository.save(intercorrencia(smart, "Cólica leve", "Grave", "Dr. Rafael Lima", "Sinais leves controlados com atendimento rápido."));

        mensagemRepository.save(mensagem(dash, "Dra. Camila Rocha", "Equipe do Haras", "Retorno confirmado", "O retorno preventivo do Dash For Me está confirmado para esta semana.", "Atendimento"));
        mensagemRepository.save(mensagem(gunna, "Haras Santa Fé", "João Ferrador", "Casqueamento pendente", "Gunna Star precisa do casqueamento antes da prova.", "Manejo"));

        usuarioRepository.save(usuario("Thiago Martins", "thiago@vet7.com", "Criador", "(85) 99999-0001"));
        usuarioRepository.save(usuario("Dra. Camila Rocha", "camila@vet7.com", "Veterinário", "(85) 99999-0002"));
        usuarioRepository.save(usuario("João Ferrador", "joao@vet7.com", "Casqueador", "(85) 99999-0003"));
        usuarioRepository.save(usuario("Dr. Rafael Lima", "rafael@vet7.com", "Odontólogo", "(85) 99999-0004"));
    }

    private Animal animal(
            String nome,
            String raca,
            Integer idade,
            Double peso,
            String finalidade,
            String pai,
            String mae,
            String avoMaterno,
            String registro,
            String sexo,
            String pelagem,
            String grauSangue,
            LocalDate nascimento,
            String propriedade,
            String cidade,
            String cep,
            String proprietario,
            String foto,
            Double valorServico,
            String tipoServico
    ) {
        Animal animal = new Animal();
        animal.setNome(nome);
        animal.setRaca(raca);
        animal.setIdade(idade);
        animal.setPeso(peso);
        animal.setFinalidade(finalidade);
        animal.setPai(pai);
        animal.setMae(mae);
        animal.setAvoMaterno(avoMaterno);
        animal.setRegistro(registro);
        animal.setSexo(sexo);
        animal.setPelagem(pelagem);
        animal.setGrauSangue(grauSangue);
        animal.setNascimento(nascimento);
        animal.setPropriedade(propriedade);
        animal.setCidade(cidade);
        animal.setCep(cep);
        animal.setProprietario(proprietario);
        animal.setFoto(foto);
        animal.setVideo("https://youtube.com/watch?v=dQw4w9WgXcQ");
        animal.setValorServico(valorServico);
        animal.setTipoServico(tipoServico);
        return animal;
    }

    private Cuidado cuidado(
            Animal animal,
            String tipo,
            LocalDate dataPrevista,
            LocalTime horaPrevista,
            String responsavel,
            String localAtendimento,
            String estimativaChegada,
            String observacao
    ) {
        Cuidado cuidado = new Cuidado();
        cuidado.setAnimal(animal);
        cuidado.setTipo(tipo);
        cuidado.setDataPrevista(dataPrevista);
        cuidado.setHoraPrevista(horaPrevista);
        cuidado.setResponsavel(responsavel);
        cuidado.setLocalAtendimento(localAtendimento);
        cuidado.setEstimativaChegada(estimativaChegada);
        cuidado.setStatusConfirmacao("Aguardando confirmação da equipe responsável");
        cuidado.setObservacao(observacao);
        return cuidado;
    }

    private Intercorrencia intercorrencia(Animal animal, String tipo, String gravidade, String responsavel, String observacao) {
        Intercorrencia intercorrencia = new Intercorrencia();
        intercorrencia.setAnimal(animal);
        intercorrencia.setTipo(tipo);
        intercorrencia.setSintoma(tipo);
        intercorrencia.setGravidade(gravidade);
        intercorrencia.setResponsavel(responsavel);
        intercorrencia.setObservacao(observacao);
        return intercorrencia;
    }

    private Mensagem mensagem(Animal animal, String remetente, String destinatario, String assunto, String texto, String tipo) {
        Mensagem mensagem = new Mensagem();
        mensagem.setAnimal(animal);
        mensagem.setRemetente(remetente);
        mensagem.setDestinatario(destinatario);
        mensagem.setAssunto(assunto);
        mensagem.setTexto(texto);
        mensagem.setTipo(tipo);
        return mensagem;
    }

    private Usuario usuario(String nome, String email, String perfil, String telefone) {
        Usuario usuario = new Usuario();
        usuario.setNome(nome);
        usuario.setEmail(email);
        usuario.setPerfil(perfil);
        usuario.setTelefone(telefone);
        return usuario;
    }
}
