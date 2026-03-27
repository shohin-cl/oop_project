package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Класс DiagnosisResult — результат ИИ-диагностики.
 * Демонстрирует: ИНКАПСУЛЯЦИЮ.
 */
public class DiagnosisResult {

    private final String        patientId;
    private final EyeDisease    disease;
    private final double        confidence;     // уверенность ИИ от 0 до 1
    private final String        recommendation;
    private final LocalDateTime createdAt;

    public DiagnosisResult(String patientId, EyeDisease disease, double confidence) {
        this.patientId      = patientId;
        this.disease        = disease;
        this.confidence     = confidence;
        this.recommendation = buildRecommendation(disease, confidence);
        this.createdAt      = LocalDateTime.now();
    }

    // ИНКАПСУЛЯЦИЯ: внутренняя логика скрыта
    private String buildRecommendation(EyeDisease d, double conf) {
        if (d == EyeDisease.HEALTHY)
            return "Патологий не выявлено. Следующий осмотр через 1 год.";
        if (conf >= 0.85)
            return "Срочно запишитесь к офтальмологу для подтверждения диагноза.";
        if (conf >= 0.60)
            return "Рекомендуется очная консультация врача в ближайшее время.";
        return "Пройдите профилактический осмотр для уточнения состояния.";
    }

    public void display() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");
        System.out.println("\n╔══════════════════════════════════════════╗");
        System.out.println("║         РЕЗУЛЬТАТ ИИ-ДИАГНОСТИКИ         ║");
        System.out.println("╠══════════════════════════════════════════╣");
        System.out.printf("║  Диагноз   : %-29s║%n", disease.getName());
        System.out.printf("║  Описание  : %-29s║%n", disease.getDescription());
        System.out.printf("║  Симптомы  : %-29s║%n", disease.getMainSymptom());
        System.out.printf("║  Уверенность ИИ: %-23s║%n",
                String.format("%.1f%%", confidence * 100));
        System.out.printf("║  Дата      : %-29s║%n", createdAt.format(fmt));
        System.out.println("╠══════════════════════════════════════════╣");
        System.out.printf("║  Рекомендация:%n║   %-41s║%n", recommendation);
        System.out.println("╚══════════════════════════════════════════╝");
    }

    // Геттеры (Инкапсуляция)
    public String        getPatientId()    { return patientId; }
    public EyeDisease    getDisease()      { return disease; }
    public double        getConfidence()   { return confidence; }
    public String        getRecommendation(){ return recommendation; }
    public LocalDateTime getCreatedAt()    { return createdAt; }
}
