package util;

import model.*;
import service.*;

import java.time.LocalDateTime;
import java.util.*;

/**
 * ConsoleUI — интерактивное консольное меню.
 * Демонстрирует использование всех ООП-концептов в связке.
 */
public class ConsoleUI {

    private final Scanner       sc;
    private final ClinicService clinic;

    public ConsoleUI() {
        this.sc     = new Scanner(System.in);
        // ПОЛИМОРФИЗМ: создаём сервис с любой реализацией AIAnalyzer
        this.clinic = new ClinicService(new RuleBasedAnalyzer());
    }

    public void run() {
        printBanner();
        boolean running = true;
        while (running) {
            printMainMenu();
            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1" -> menuPatients();
                case "2" -> menuDoctors();
                case "3" -> menuDiagnosis();
                case "4" -> menuAppointments();
                case "5" -> menuSwitchAI();
                case "6" -> clinic.printStats();
                case "0" -> { running = false; printGoodbye(); }
                default  -> System.out.println("  ⚠ Неверный выбор. Попробуйте снова.");
            }
        }
        sc.close();
    }

    // ─── МЕНЮ: Пациенты ───────────────────────────────────────────────────────
    private void menuPatients() {
        System.out.println("\n  ══ УПРАВЛЕНИЕ ПАЦИЕНТАМИ ══");
        System.out.println("  1. Список пациентов");
        System.out.println("  2. Информация о пациенте");
        System.out.println("  3. Зарегистрировать пациента");
        System.out.println("  0. Назад");
        System.out.print("  Выбор: ");
        switch (sc.nextLine().trim()) {
            case "1" -> {
                System.out.println();
                clinic.getAllPatients().forEach(p ->
                        System.out.println("  " + p.getId() + " | " + p.toString()));
            }
            case "2" -> {
                System.out.print("  Введите ID пациента: ");
                clinic.findPatient(sc.nextLine().trim())
                      .ifPresentOrElse(
                          Patient::displayInfo,
                          () -> System.out.println("  Пациент не найден.")
                      );
            }
            case "3" -> {
                System.out.print("  ФИО: ");             String name  = sc.nextLine().trim();
                System.out.print("  Email: ");            String email = sc.nextLine().trim();
                System.out.print("  Телефон: ");          String phone = sc.nextLine().trim();
                System.out.print("  Возраст: ");          int age      = Integer.parseInt(sc.nextLine().trim());
                Patient p = clinic.registerPatient(name, email, phone, age);
                System.out.println("  ✓ Пациент зарегистрирован. ID: " + p.getId());
            }
        }
    }

    // ─── МЕНЮ: Врачи ──────────────────────────────────────────────────────────
    private void menuDoctors() {
        System.out.println("\n  ══ УПРАВЛЕНИЕ ВРАЧАМИ ══");
        System.out.println("  1. Список врачей");
        System.out.println("  2. Доступные врачи");
        System.out.println("  0. Назад");
        System.out.print("  Выбор: ");
        switch (sc.nextLine().trim()) {
            case "1" -> clinic.getAllDoctors().forEach(d -> {
                System.out.println();
                d.displayInfo();
            });
            case "2" -> {
                System.out.println("\n  Доступные врачи:");
                clinic.getAvailableDoctors().forEach(d ->
                        System.out.println("  " + d.getId() + " | " + d.getFullName()
                                + " — " + d.getSpecialization()));
            }
        }
    }

    // ─── МЕНЮ: ИИ-Диагностика ─────────────────────────────────────────────────
    private void menuDiagnosis() {
        System.out.println("\n  ══ ИИ-ДИАГНОСТИКА БОЛЕЗНЕЙ ГЛАЗ ══");
        System.out.println("  Текущая модель: " + clinic.getCurrentModelName());
        System.out.print("\n  Введите ID пациента: ");
        String pid = sc.nextLine().trim();
        Optional<Patient> op = clinic.findPatient(pid);
        if (op.isEmpty()) { System.out.println("  Пациент не найден."); return; }

        System.out.println("\n  Опишите симптомы пациента");
        System.out.println("  (например: боль в глазах, туман, высокое давление):");
        System.out.print("  > ");
        String symptoms = sc.nextLine().trim();
        if (symptoms.isEmpty()) { System.out.println("  Симптомы не введены."); return; }

        System.out.println("\n  🔍 Анализ симптомов...");
        DiagnosisResult result = clinic.diagnose(pid, symptoms);
        result.display();

        System.out.print("\n  Хотите записать пациента к врачу? (д/н): ");
        if (sc.nextLine().trim().equalsIgnoreCase("д")) {
            menuBookAfterDiagnosis(pid);
        }
    }

    // ─── МЕНЮ: Записи ─────────────────────────────────────────────────────────
    private void menuAppointments() {
        System.out.println("\n  ══ ЗАПИСИ К ВРАЧУ ══");
        System.out.println("  1. Все записи");
        System.out.println("  2. Новая запись");
        System.out.println("  0. Назад");
        System.out.print("  Выбор: ");
        switch (sc.nextLine().trim()) {
            case "1" -> {
                var appts = clinic.getAllAppointments();
                if (appts.isEmpty()) { System.out.println("  Записей пока нет."); return; }
                System.out.println();
                appts.forEach(a -> a.display(
                        clinic.getPatientName(a.getPatientId()),
                        clinic.getDoctorName(a.getDoctorId())));
            }
            case "2" -> menuBookAfterDiagnosis(null);
        }
    }

    private void menuBookAfterDiagnosis(String preFilledPatientId) {
        try {
            String pid = preFilledPatientId;
            if (pid == null) {
                System.out.print("  ID пациента: ");
                pid = sc.nextLine().trim();
            }
            System.out.println("\n  Доступные врачи:");
            clinic.getAvailableDoctors().forEach(d ->
                    System.out.println("  " + d.getId() + " — " + d.getFullName()
                            + " (" + d.getSpecialization() + ")"));
            System.out.print("  ID врача: ");
            String did = sc.nextLine().trim();

            LocalDateTime dt = LocalDateTime.now().plusDays(1)
                    .withHour(9).withMinute(0).withSecond(0).withNano(0);
            Appointment a = clinic.bookAppointment(pid, did, dt);
            System.out.println("  ✓ Запись создана (ID: " + a.getId() + ")");
            a.display(clinic.getPatientName(pid), clinic.getDoctorName(did));
        } catch (Exception e) {
            System.out.println("  ⚠ Ошибка: " + e.getMessage());
        }
    }

    // ─── МЕНЮ: Переключить ИИ-модель ──────────────────────────────────────────
    private void menuSwitchAI() {
        System.out.println("\n  ══ СМЕНА ИИ-МОДЕЛИ (Полиморфизм) ══");
        System.out.println("  Текущая: " + clinic.getCurrentModelName());
        System.out.println("  1. Rule-Based Analyzer v1.0  (анализ по ключевым словам)");
        System.out.println("  2. EyeNet ML Model v2.3       (симуляция нейросети)");
        System.out.println("  0. Назад");
        System.out.print("  Выбор: ");
        switch (sc.nextLine().trim()) {
            case "1" -> clinic.switchAnalyzer(new RuleBasedAnalyzer());
            case "2" -> clinic.switchAnalyzer(new MLAnalyzer());
        }
    }

    // ─── Вспомогательные методы ───────────────────────────────────────────────
    private void printBanner() {
        System.out.println("""
                
                ╔═══════════════════════════════════════════════════════╗
                ║      👁  EYE CLINIC AI — Система диагностики глаз     ║
                ║         Преддипломная практика · КБТУ · ООП           ║
                ╚═══════════════════════════════════════════════════════╝
                """);
    }

    private void printMainMenu() {
        System.out.println("""
                
                ┌─────────────────────────────────────┐
                │           ГЛАВНОЕ МЕНЮ              │
                ├─────────────────────────────────────┤
                │  1. Пациенты                        │
                │  2. Врачи                           │
                │  3. ИИ-Диагностика 🔍               │
                │  4. Записи к врачу                  │
                │  5. Сменить ИИ-модель               │
                │  6. Статистика                      │
                │  0. Выход                           │
                └─────────────────────────────────────┘""");
        System.out.print("  Выбор: ");
    }

    private void printGoodbye() {
        System.out.println("\n  До свидания! 👁\n");
    }
}
