package service;

import model.DiagnosisResult;

/**
 * Интерфейс AIAnalyzer — контракт для ИИ-анализатора.
 * Демонстрирует: ПОЛИМОРФИЗМ через интерфейс.
 * Разные реализации дают разные алгоритмы диагностики.
 */
public interface AIAnalyzer {

    /**
     * Анализирует симптомы пациента и возвращает диагноз.
     *
     * @param patientId  ID пациента
     * @param symptoms   описание симптомов
     * @return результат диагностики
     */
    DiagnosisResult analyze(String patientId, String symptoms);

    /**
     * Возвращает название/версию модели ИИ.
     */
    String getModelName();
}
