package service;

import model.DiagnosisResult;
import model.EyeDisease;

import java.util.Random;

/**
 * MLAnalyzer — симуляция ML-модели (нейросети).
 * Демонстрирует: ПОЛИМОРФИЗМ — тот же интерфейс AIAnalyzer,
 * другой алгоритм диагностики.
 *
 * В реальном дипломном проекте здесь будет вызов CNN/ResNet
 * для анализа фотографий глазного дна.
 */
public class MLAnalyzer implements AIAnalyzer {

    // Имитация весовых коэффициентов модели
    private final double[] weights = {0.22, 0.18, 0.15, 0.12, 0.14, 0.19};
    private final Random   rng;

    public MLAnalyzer() {
        this.rng = new Random(42); // фиксированный seed для воспроизводимости
    }

    @Override
    public DiagnosisResult analyze(String patientId, String symptoms) {
        // Симуляция: по длине симптомов выбираем «вектор признаков»
        int idx = Math.abs(symptoms.hashCode()) % EyeDisease.values().length;
        EyeDisease disease = EyeDisease.values()[idx];

        // Уверенность — базовый вес + небольшой шум (имитация softmax)
        double confidence = weights[idx % weights.length]
                          + 0.45 + (rng.nextDouble() * 0.15);
        confidence = Math.min(confidence, 0.97);

        return new DiagnosisResult(patientId, disease, confidence);
    }

    @Override
    public String getModelName() {
        return "EyeNet ML Model v2.3 (CNN-based)";
    }
}
