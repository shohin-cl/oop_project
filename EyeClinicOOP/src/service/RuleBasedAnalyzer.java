package service;

import model.DiagnosisResult;
import model.EyeDisease;

import java.util.HashMap;
import java.util.Map;

/**
 * RuleBasedAnalyzer — диагностика на основе ключевых слов (правил).
 * Демонстрирует: ПОЛИМОРФИЗМ (реализация интерфейса AIAnalyzer).
 */
public class RuleBasedAnalyzer implements AIAnalyzer {

    // ИНКАПСУЛЯЦИЯ: база правил скрыта внутри класса
    private final Map<String[], EyeDisease> rules;

    public RuleBasedAnalyzer() {
        rules = new HashMap<>();
        rules.put(new String[]{"давление", "глаукома", "боль", "зрительный нерв", "туман"}, EyeDisease.GLAUCOMA);
        rules.put(new String[]{"мутность", "хрусталик", "катаракта", "пелена", "белый"}, EyeDisease.CATARACT);
        rules.put(new String[]{"диабет", "ретинопатия", "пятна", "сетчатка", "кровоизлияние"}, EyeDisease.DIABETIC_RET);
        rules.put(new String[]{"макула", "центральное", "деградация", "возраст", "центр"}, EyeDisease.MACULAR_DEG);
        rules.put(new String[]{"красный", "конъюнктивит", "выделения", "зуд", "слезотечение"}, EyeDisease.CONJUNCTIVITIS);
    }

    @Override
    public DiagnosisResult analyze(String patientId, String symptoms) {
        String lower = symptoms.toLowerCase();
        EyeDisease best    = EyeDisease.HEALTHY;
        double     bestConf = 0.30;

        for (Map.Entry<String[], EyeDisease> entry : rules.entrySet()) {
            int matches = 0;
            for (String keyword : entry.getKey()) {
                if (lower.contains(keyword)) matches++;
            }
            if (matches > 0) {
                // уверенность зависит от количества совпавших ключевых слов
                double conf = Math.min(0.50 + matches * 0.12, 0.95);
                if (conf > bestConf) {
                    bestConf = conf;
                    best     = entry.getValue();
                }
            }
        }
        return new DiagnosisResult(patientId, best, bestConf);
    }

    @Override
    public String getModelName() {
        return "Rule-Based Analyzer v1.0";
    }
}
