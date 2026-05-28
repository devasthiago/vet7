package br.com.vet7.controller;

import java.util.List;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.ArrayList;

final class DemoData {

    private static final Map<String, Map<String, String>> USER_HORSES = new LinkedHashMap<>();
    private static final Map<String, Map<String, String>> DOCUMENTS = new LinkedHashMap<>();
    private static final Map<String, Map<String, String>> TRASHED_DOCUMENTS = new LinkedHashMap<>();

    static {
        seedHorses().forEach(horse -> USER_HORSES.put(horse.get("id"), new LinkedHashMap<>(horse)));
        seedDocuments().forEach(document -> DOCUMENTS.put(document.get("id"), new LinkedHashMap<>(document)));
    }

    private DemoData() {
    }

    static List<Map<String, String>> horses() {
        return new ArrayList<>(USER_HORSES.values());
    }

    private static List<Map<String, String>> seedHorses() {
        return List.of(
                map("id", "1", "nome", "Dash For Me", "pai", "Gunner Dun It Again", "mae", "Arc Custom ChicOlena", "avo", "Smart Chic Olena", "raca", "Quarto de Milha", "registro", "P240504", "sexo", "Macho", "pelagem", "Alazao", "sangue", "Puro de Origem", "nascimento", "10/10/2015", "local", "Haras Sao Jorge", "cidade", "Fortaleza - CE", "cep", "60175175", "proprietario", "Thiago Martins", "status", "Estavel", "alerta", "Dieta registrada", "foto", "/img/horse-dash-v2.jpg", "idade", "9 anos", "peso", "476 kg"),
                map("id", "2", "nome", "Gunna Star", "pai", "Wimpys Little Step", "mae", "Miss Silver Gun", "avo", "Hollywood Dun It", "raca", "Quarto de Milha", "registro", "P198772", "sexo", "Macho", "pelagem", "Baio", "sangue", "Puro de Origem", "nascimento", "02/12/2016", "local", "Haras Santa Fe", "cidade", "Caucaia - CE", "cep", "61600000", "proprietario", "Haras Santa Fe", "status", "Observar", "alerta", "Consumo de agua", "foto", "/img/horse-gunna-v2.jpg", "idade", "7 anos", "peso", "452 kg"),
                map("id", "3", "nome", "Smart Spook", "pai", "Smart Little Lena", "mae", "Spook Miss Blue", "avo", "Peppy San Badger", "raca", "Mangalarga", "registro", "M778201", "sexo", "Femea", "pelagem", "Castanha", "sangue", "PO", "nascimento", "18/04/2013", "local", "Haras Boa Vista", "cidade", "Itaitinga - CE", "cep", "61880000", "proprietario", "Roberto Lima", "status", "Consulta", "alerta", "Retorno veterinario", "foto", "/img/horse-smart-v2.jpg", "idade", "11 anos", "peso", "489 kg"),
                map("id", "4", "nome", "Colonels Smoking", "pai", "Colonels Smoking Gun", "mae", "Princess Gold", "avo", "Doc O'Lena", "raca", "Paint Horse", "registro", "PH442901", "sexo", "Macho", "pelagem", "Tordilho", "sangue", "Puro de Origem", "nascimento", "21/08/2018", "local", "Haras Estrela", "cidade", "Aquiraz - CE", "cep", "61700000", "proprietario", "Haras Estrela", "status", "Estavel", "alerta", "Documento salvo", "foto", "/img/horse-colonels-v2.jpg", "idade", "6 anos", "peso", "441 kg")
        );
    }

    static Map<String, String> horseById(String id) {
        return USER_HORSES.getOrDefault(id, horses().get(0));
    }

    static void updateHorse(String id, Map<String, String> values) {
        Map<String, String> horse = USER_HORSES.get(id);
        if (horse == null) {
            return;
        }

        List.of("nome", "raca", "idade", "peso", "status", "local", "cidade", "alerta").forEach(key -> {
            String value = values.get(key);
            if (value != null && !value.isBlank()) {
                horse.put(key, value);
            }
        });
    }

    static void removeHorse(String id) {
        USER_HORSES.remove(id);
    }

    static List<Map<String, String>> documents() {
        return new ArrayList<>(DOCUMENTS.values());
    }

    static List<Map<String, String>> trashedDocuments() {
        return new ArrayList<>(TRASHED_DOCUMENTS.values());
    }

    static Map<String, String> documentById(String id) {
        Map<String, String> document = DOCUMENTS.get(id);
        if (document != null) {
            return document;
        }
        return documents().isEmpty() ? newDocument() : documents().get(0);
    }

    static Map<String, String> newDocument() {
        return map("id", "", "tipo", "PDF", "titulo", "", "animal", "Dash For Me", "descricao", "", "data", "Hoje", "hora", "Agora", "retencao", "");
    }

    static void saveDocument(Map<String, String> values) {
        String id = values.get("id");
        if (id == null || id.isBlank()) {
            id = String.valueOf(System.currentTimeMillis());
        }

        DOCUMENTS.put(id, map(
                "id", id,
                "tipo", valueOr(values, "tipo", "PDF"),
                "titulo", valueOr(values, "titulo", "Novo documento"),
                "animal", valueOr(values, "animal", "Dash For Me"),
                "descricao", valueOr(values, "descricao", "Documento salvo no prontuario."),
                "data", valueOr(values, "data", "Hoje"),
                "hora", valueOr(values, "hora", "Agora"),
                "retencao", ""
        ));
    }

    static void trashDocument(String id) {
        Map<String, String> document = DOCUMENTS.remove(id);
        if (document == null) {
            return;
        }
        Map<String, String> trashed = new LinkedHashMap<>(document);
        trashed.put("retencao", "90 dias restantes");
        TRASHED_DOCUMENTS.put(id, trashed);
    }

    private static List<Map<String, String>> seedDocuments() {
        return List.of(
                map("id", "1", "tipo", "PDF", "titulo", "Exame clinico - Smart Spook", "animal", "Smart Spook", "descricao", "Salvo hoje no prontuario.", "data", "Hoje", "hora", "08:40", "retencao", ""),
                map("id", "2", "tipo", "IMG", "titulo", "Receita alimentar - Dash For Me", "animal", "Dash For Me", "descricao", "Plano anexado ao manejo diario.", "data", "Ontem", "hora", "16:20", "retencao", ""),
                map("id", "3", "tipo", "DOC", "titulo", "Orientacao de bem-estar", "animal", "Gunna Star", "descricao", "Observacao de consumo de agua e comportamento.", "data", "12/05", "hora", "10:15", "retencao", "")
        );
    }

    private static String valueOr(Map<String, String> values, String key, String fallback) {
        String value = values.get(key);
        return value == null || value.isBlank() ? fallback : value;
    }

    static List<Map<String, String>> alerts() {
        return List.of(
                Map.of("tipo", "Alimentacao", "animal", "Dash For Me", "data", "Hoje", "status", "Registrada"),
                Map.of("tipo", "Hidratacao", "animal", "Gunna Star", "data", "Hoje", "status", "Observar"),
                Map.of("tipo", "Consulta", "animal", "Smart Spook", "data", "18 Maio", "status", "Agendada")
        );
    }

    static List<Map<String, String>> history() {
        return List.of(
                Map.of("tipo", "Consulta clinica", "data", "12/05/2026", "detalhe", "Documento do atendimento salvo no prontuario."),
                Map.of("tipo", "Plano alimentar", "data", "02/05/2026", "detalhe", "Dieta ajustada conforme peso e rotina do animal."),
                Map.of("tipo", "Bem-estar", "data", "18/04/2026", "detalhe", "Escore corporal e comportamento registrados."),
                Map.of("tipo", "Documento", "data", "04/04/2026", "detalhe", "Receita veterinaria anexada ao animal.")
        );
    }

    static List<Map<String, String>> schedule() {
        return List.of(
                Map.of("hora", "08:00", "titulo", "Alimentacao da manha", "animal", "Dash For Me", "status", "Confirmada"),
                Map.of("hora", "10:30", "titulo", "Checar agua e comportamento", "animal", "Gunna Star", "status", "Pendente"),
                Map.of("hora", "15:00", "titulo", "Consulta preventiva", "animal", "Smart Spook", "status", "Agendada")
        );
    }

    static List<Map<String, String>> messages() {
        return List.of(
                map("nome", "Documento salvo", "texto", "Receita alimentar anexada ao prontuario de Dash For Me.", "hora", "Agora", "foto", "/img/horse-dash-v2.jpg", "acao", "false"),
                map("nome", "Dra. Camila Rocha", "texto", "O retorno do Smart Spook ficou confirmado para 18/05.", "hora", "11:30", "foto", "/img/horse-smart-v2.jpg", "acao", "false"),
                map("nome", "Haras Santa Fe", "texto", "Gunna Star precisa do casqueamento antes da prova.", "hora", "10:15", "foto", "/img/horse-gunna-v2.jpg", "acao", "false"),
                map("nome", "Dr. Rafael Lima", "texto", "Dash For Me segue com parametros normais.", "hora", "Ontem", "foto", "/img/horse-dash-v2.jpg", "acao", "false")
        );
    }

    static List<Map<String, String>> edgeSignals() {
        return List.of(
                map("animal", "Dash For Me", "sinal", "Atividade", "valor", "82%", "estado", "Normal", "detalhe", "Padrao compativel com pastejo e descanso."),
                map("animal", "Gunna Star", "sinal", "Temperatura", "valor", "38,6 C", "estado", "Atencao", "detalhe", "Leitura local acima da media individual."),
                map("animal", "Smart Spook", "sinal", "Consumo de agua", "valor", "17 L", "estado", "Baixo", "detalhe", "Queda detectada pelo bebedouro inteligente."),
                map("animal", "Colonels Smoking", "sinal", "Tempo em baia", "valor", "2h14", "estado", "Normal", "detalhe", "Sem indicio de agitacao ou isolamento.")
        );
    }

    static List<Map<String, String>> edgeEvents() {
        return List.of(
                map("hora", "07:42", "titulo", "Alerta processado na borda", "texto", "Gateway do piquete cruzou temperatura, movimento e consumo sem depender da nuvem."),
                map("hora", "08:10", "titulo", "Sincronizacao pendente", "texto", "3 eventos ficam salvos localmente ate a internet voltar."),
                map("hora", "08:35", "titulo", "Manejo recomendado", "texto", "Smart Spook deve ser observado antes da alimentacao da tarde.")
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
