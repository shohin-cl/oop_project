package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Класс Appointment — запись пациента к врачу.
 * Демонстрирует: ИНКАПСУЛЯЦИЮ.
 */
public class Appointment {

    public enum Status { SCHEDULED, COMPLETED, CANCELLED }

    private final String        id;
    private final String        patientId;
    private final String        doctorId;
    private       LocalDateTime dateTime;
    private       Status        status;
    private       String        notes;

    private static final DateTimeFormatter FMT =
            DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");

    public Appointment(String id, String patientId, String doctorId, LocalDateTime dateTime) {
        this.id        = id;
        this.patientId = patientId;
        this.doctorId  = doctorId;
        this.dateTime  = dateTime;
        this.status    = Status.SCHEDULED;
        this.notes     = "";
    }

    public void display(String patientName, String doctorName) {
        System.out.println("  ┌─────────────────────────────────────┐");
        System.out.printf("  │ ID     : %-28s│%n", id);
        System.out.printf("  │ Пациент: %-28s│%n", patientName);
        System.out.printf("  │ Врач   : %-28s│%n", doctorName);
        System.out.printf("  │ Дата   : %-28s│%n", dateTime.format(FMT));
        System.out.printf("  │ Статус : %-28s│%n", statusLabel());
        if (!notes.isEmpty())
            System.out.printf("  │ Заметки: %-28s│%n", notes);
        System.out.println("  └─────────────────────────────────────┘");
    }

    private String statusLabel() {
        return switch (status) {
            case SCHEDULED  -> "Запланирован ✓";
            case COMPLETED  -> "Завершён ✓";
            case CANCELLED  -> "Отменён ✗";
        };
    }

    // Геттеры и сеттеры
    public String        getId()         { return id; }
    public String        getPatientId()  { return patientId; }
    public String        getDoctorId()   { return doctorId; }
    public LocalDateTime getDateTime()   { return dateTime; }
    public Status        getStatus()     { return status; }
    public String        getNotes()      { return notes; }

    public void setStatus(Status status) { this.status = status; }
    public void setNotes(String notes)   { this.notes  = notes; }
    public void setDateTime(LocalDateTime dt) { this.dateTime = dt; }
}
