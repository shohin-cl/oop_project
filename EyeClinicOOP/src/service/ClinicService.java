package service;

import model.*;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * ClinicService — сервисный слой клиники.
 * Управляет пациентами, врачами, записями и диагностикой.
 * Демонстрирует: ИНКАПСУЛЯЦИЮ (скрытое хранилище данных).
 */
public class ClinicService {

    // ИНКАПСУЛЯЦИЯ: хранилища скрыты, доступ только через методы
    private final Map<String, Patient>      patients     = new LinkedHashMap<>();
    private final Map<String, Doctor>       doctors      = new LinkedHashMap<>();
    private final Map<String, Appointment>  appointments = new LinkedHashMap<>();
    private final List<DiagnosisResult>     diagnoses    = new ArrayList<>();

    // ПОЛИМОРФИЗМ: тип — интерфейс, а не конкретный класс
    private AIAnalyzer aiAnalyzer;
    private int        idCounter = 1000;

    public ClinicService(AIAnalyzer aiAnalyzer) {
        this.aiAnalyzer = aiAnalyzer;
        seedData(); // заполнить тестовыми данными
    }

    // ─── Переключение ИИ-модели (Полиморфизм) ────────────────────────────────
    public void switchAnalyzer(AIAnalyzer newAnalyzer) {
        this.aiAnalyzer = newAnalyzer;
        System.out.println("  ИИ-модель переключена на: " + newAnalyzer.getModelName());
    }

    public String getCurrentModelName() {
        return aiAnalyzer.getModelName();
    }

    // ─── Пациенты ─────────────────────────────────────────────────────────────
    public Patient registerPatient(String name, String email, String phone, int age) {
        String id = "P" + (++idCounter);
        Patient p = new Patient(id, name, email, phone, age);
        patients.put(id, p);
        return p;
    }

    public Optional<Patient> findPatient(String id) {
        return Optional.ofNullable(patients.get(id));
    }

    public Collection<Patient> getAllPatients() {
        return patients.values();
    }

    // ─── Врачи ────────────────────────────────────────────────────────────────
    public Doctor registerDoctor(String name, String email, String phone,
                                  String spec, int exp) {
        String id = "D" + (++idCounter);
        Doctor d  = new Doctor(id, name, email, phone, spec, exp);
        doctors.put(id, d);
        return d;
    }

    public Optional<Doctor> findDoctor(String id) {
        return Optional.ofNullable(doctors.get(id));
    }

    public Collection<Doctor> getAllDoctors() {
        return doctors.values();
    }

    public List<Doctor> getAvailableDoctors() {
        return doctors.values().stream()
                .filter(Doctor::isAvailable)
                .collect(Collectors.toList());
    }

    // ─── ИИ-диагностика ───────────────────────────────────────────────────────
    public DiagnosisResult diagnose(String patientId, String symptoms) {
        Patient p = patients.get(patientId);
        if (p == null) throw new IllegalArgumentException("Пациент не найден: " + patientId);

        // ПОЛИМОРФИЗМ: вызов через интерфейс — не знаем какая именно реализация
        DiagnosisResult result = aiAnalyzer.analyze(patientId, symptoms);
        diagnoses.add(result);

        // Добавить диагноз в историю пациента
        p.addMedicalRecord(result.getDisease().getName()
                + " (уверенность: " + String.format("%.0f%%", result.getConfidence() * 100) + ")");
        return result;
    }

    public List<DiagnosisResult> getDiagnosesForPatient(String patientId) {
        return diagnoses.stream()
                .filter(d -> d.getPatientId().equals(patientId))
                .collect(Collectors.toList());
    }

    // ─── Запись к врачу ───────────────────────────────────────────────────────
    public Appointment bookAppointment(String patientId, String doctorId,
                                        LocalDateTime dateTime) {
        if (!patients.containsKey(patientId))
            throw new IllegalArgumentException("Пациент не найден.");
        Doctor doc = doctors.get(doctorId);
        if (doc == null)
            throw new IllegalArgumentException("Врач не найден.");
        if (!doc.isAvailable())
            throw new IllegalStateException("Врач недоступен.");

        String id = "A" + (++idCounter);
        Appointment appt = new Appointment(id, patientId, doctorId, dateTime);
        appointments.put(id, appt);
        return appt;
    }

    public Collection<Appointment> getAllAppointments() {
        return appointments.values();
    }

    public Optional<Appointment> findAppointment(String id) {
        return Optional.ofNullable(appointments.get(id));
    }

    // ─── Вспомогательные методы ───────────────────────────────────────────────
    public String getPatientName(String id) {
        return patients.containsKey(id) ? patients.get(id).getFullName() : "Неизвестно";
    }

    public String getDoctorName(String id) {
        return doctors.containsKey(id) ? doctors.get(id).getFullName() : "Неизвестно";
    }

    public void printStats() {
        System.out.println("\n  📊 Статистика клиники:");
        System.out.println("     Пациентов   : " + patients.size());
        System.out.println("     Врачей      : " + doctors.size());
        System.out.println("     Записей     : " + appointments.size());
        System.out.println("     Диагнозов   : " + diagnoses.size());
        System.out.println("     ИИ-модель   : " + aiAnalyzer.getModelName());
    }

    // ─── Начальные данные ─────────────────────────────────────────────────────
    private void seedData() {
        // Врачи
        registerDoctor("Айгерим Бекова",  "bekov@clinic.kz",   "+7-701-111-0001", "Офтальмолог",          12);
        registerDoctor("Серик Джаксыбеков","dzhaks@clinic.kz", "+7-701-111-0002", "Ретинолог",             8);
        registerDoctor("Дана Нурланова",  "nurlan@clinic.kz",  "+7-701-111-0003", "Детский офтальмолог",   5);

        // Пациенты
        registerPatient("Алмас Сейткали",  "almas@mail.kz",    "+7-777-222-0001", 34);
        registerPatient("Жанна Ахметова",  "zhanna@mail.kz",   "+7-777-222-0002", 58);
        registerPatient("Руслан Тулеев",   "ruslan@mail.kz",   "+7-777-222-0003", 45);
    }
}
