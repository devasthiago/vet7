package br.com.vet7.controller;

import java.util.List;
import java.util.LinkedHashMap;
import java.util.Map;

final class DemoData {

    private DemoData() {
    }

    static List<Map<String, String>> horses() {
        return List.of(
                map("id", "1", "nome", "Dash For Me", "pai", "Gunner Dun It Again", "mae", "Arc Custom ChicOlena", "avo", "Smart Chic Olena", "raca", "Quarto de Milha", "registro", "P240504", "sexo", "Macho", "pelagem", "Alazao", "sangue", "Puro de Origem", "nascimento", "10/10/2015", "local", "Haras Sao Jorge", "cidade", "Fortaleza - CE", "cep", "60175175", "proprietario", "Thiago Martins", "status", "Garanhao", "alerta", "Vacina em dia", "foto", "/img/horse-dash-v2.jpg", "idade", "9 anos", "peso", "476 kg", "video", "https://youtube.com/watch?v=dQw4w9WgXcQ", "valorCobertura", "R$ 5.000,00", "tipoServico", "Cobertura"),
                map("id", "2", "nome", "Gunna Star", "pai", "Wimpys Little Step", "mae", "Miss Silver Gun", "avo", "Hollywood Dun It", "raca", "Quarto de Milha", "registro", "P198772", "sexo", "Macho", "pelagem", "Baio", "sangue", "Puro de Origem", "nascimento", "02/12/2016", "local", "Haras Santa Fe", "cidade", "Caucaia - CE", "cep", "61600000", "proprietario", "Haras Santa Fe", "status", "Garanhao", "alerta", "Casqueamento hoje", "foto", "/img/horse-gunna-v2.jpg", "idade", "7 anos", "peso", "452 kg", "video", "https://youtube.com/watch?v=dQw4w9WgXcQ", "valorCobertura", "R$ 3.500,00", "tipoServico", "Cobertura"),
                map("id", "3", "nome", "Smart Spook", "pai", "Smart Little Lena", "mae", "Spook Miss Blue", "avo", "Peppy San Badger", "raca", "Mangalarga", "registro", "M778201", "sexo", "Femea", "pelagem", "Castanha", "sangue", "PO", "nascimento", "18/04/2013", "local", "Haras Boa Vista", "cidade", "Itaitinga - CE", "cep", "61880000", "proprietario", "Roberto Lima", "status", "Matriz", "alerta", "Retorno veterinario", "foto", "/img/horse-smart-v2.jpg", "idade", "11 anos", "peso", "489 kg", "video", "https://youtube.com/watch?v=dQw4w9WgXcQ", "valorCobertura", "-", "tipoServico", "Indisponivel"),
                map("id", "4", "nome", "Colonels Smoking", "pai", "Colonels Smoking Gun", "mae", "Princess Gold", "avo", "Doc O'Lena", "raca", "Paint Horse", "registro", "PH442901", "sexo", "Macho", "pelagem", "Tordilho", "sangue", "Puro de Origem", "nascimento", "21/08/2018", "local", "Haras Estrela", "cidade", "Aquiraz - CE", "cep", "61700000", "proprietario", "Haras Estrela", "status", "Garanhao", "alerta", "Odontologia em 12 dias", "foto", "/img/horse-colonels-v2.jpg", "idade", "6 anos", "peso", "441 kg", "video", "https://youtube.com/watch?v=dQw4w9WgXcQ", "valorCobertura", "R$ 6.000,00", "tipoServico", "Cobertura")
        );
    }

    static Map<String, String> horseById(String id) {
        return horses().stream()
                .filter(horse -> id.equals(horse.get("id")))
                .findFirst()
                .orElse(horses().get(0));
    }

    static List<Map<String, String>> alerts() {
        return List.of(
                Map.of("tipo", "Vermifugacao", "animal", "Dash For Me", "data", "Hoje", "status", "Confirmado"),
                Map.of("tipo", "Casqueamento", "animal", "Gunna Star", "data", "15 Maio", "status", "Pendente"),
                Map.of("tipo", "Consulta", "animal", "Smart Spook", "data", "18 Maio", "status", "Agendado")
        );
    }

    static List<Map<String, String>> history() {
        return List.of(
                Map.of("tipo", "Consulta clinica", "data", "12/05/2026", "detalhe", "Exame fisico sem alteracoes relevantes."),
                Map.of("tipo", "Vacinacao", "data", "02/05/2026", "detalhe", "Influenza equina e encefalomielite registradas."),
                Map.of("tipo", "Odontologia", "data", "18/04/2026", "detalhe", "Ajuste de pontas dentarias e orientacao alimentar."),
                Map.of("tipo", "Intercorrencia", "data", "04/04/2026", "detalhe", "Sinais leves de colica resolvidos com atendimento rapido.")
        );
    }

    static List<Map<String, String>> schedule() {
        return List.of(
                Map.of("hora", "08:00", "titulo", "Vermifugacao", "animal", "Dash For Me", "status", "Confirmada"),
                Map.of("hora", "10:30", "titulo", "Casqueamento", "animal", "Gunna Star", "status", "Pendente"),
                Map.of("hora", "15:00", "titulo", "Consulta preventiva", "animal", "Smart Spook", "status", "Agendada")
        );
    }

    static List<Map<String, String>> messages() {
        return List.of(
                map("nome", "Proposta recebida", "texto", "Comprador: Rafael Andrade. Animal: Dash For Me. Servico: Cobertura - Semen congelado. Quantidade: 2. Oferta unit: R$ 4.000,00. Total: R$ 8.000,00.", "hora", "Agora", "foto", "/img/horse-dash-v2.jpg", "proposta", "true"),
                map("nome", "Dra. Camila Rocha", "texto", "O retorno do Smart Spook ficou confirmado para 18/05.", "hora", "11:30", "foto", "/img/horse-smart-v2.jpg", "proposta", "false"),
                map("nome", "Haras Santa Fe", "texto", "Gunna Star precisa do casqueamento antes da prova.", "hora", "10:15", "foto", "/img/horse-gunna-v2.jpg", "proposta", "false"),
                map("nome", "Dr. Rafael Lima", "texto", "Dash For Me segue com parametros normais.", "hora", "Ontem", "foto", "/img/horse-dash-v2.jpg", "proposta", "false")
        );
    }

    private static Map<String, String> map(String... values) {
        Map<String, String> data = new LinkedHashMap<>();
        for (int i = 0; i < values.length; i += 2) {
            data.put(values[i], values[i + 1]);
        }
        return data;
    }
}
