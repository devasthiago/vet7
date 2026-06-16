package br.com.vet7.service;

import br.com.vet7.model.Cuidado;
import br.com.vet7.repository.CuidadoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;

@Service
public class AlertaPreventivoService {

    private final CuidadoRepository cuidadoRepository;

    public AlertaPreventivoService(CuidadoRepository cuidadoRepository) {
        this.cuidadoRepository = cuidadoRepository;
    }

    public List<Cuidado> alertasAtivos() {
        LocalDate limite = LocalDate.now().plusDays(15);
        return cuidadoRepository.findByConcluidoFalseOrderByDataPrevistaAsc()
                .stream()
                .filter(cuidado -> cuidado.getDataPrevista() != null)
                .filter(cuidado -> !cuidado.getDataPrevista().isAfter(limite))
                .sorted(Comparator.comparing(Cuidado::getDataPrevista))
                .toList();
    }

    public long totalAlertasAtivos() {
        return alertasAtivos().size();
    }

    public String classificar(Cuidado cuidado) {
        if (cuidado.getDataPrevista() == null) {
            return "Sem data";
        }

        LocalDate hoje = LocalDate.now();
        if (cuidado.getDataPrevista().isBefore(hoje)) {
            return "Atrasado";
        }

        if (cuidado.getDataPrevista().isEqual(hoje)) {
            return "Hoje";
        }

        if (!cuidado.getDataPrevista().isAfter(hoje.plusDays(7))) {
            return "Esta semana";
        }

        return "Programado";
    }
}
