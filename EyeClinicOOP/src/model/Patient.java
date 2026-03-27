package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Класс Patient — пациент клиники.
 * Демонстрирует: НАСЛЕДОВАНИЕ от Person.
 */
public class Patient extends Person {

    private int age;
    private List<String> medicalHistory;   // история болезней

    public Patient(String id, String fullName, String email, String phone, int age) {
        super(id, fullName, email, phone);  // вызов конструктора родителя
        this.age            = age;
        this.medicalHistory = new ArrayList<>();
    }

    // НАСЛЕДОВАНИЕ: реализуем абстрактные методы родителя
    @Override
    public String getRole() {
        return "Пациент";
    }

    @Override
    public void displayInfo() {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║         ИНФОРМАЦИЯ О ПАЦИЕНТЕ        ║");
        System.out.println("╠══════════════════════════════════════╣");
        System.out.printf("║  ID     : %-27s║%n", getId());
        System.out.printf("║  ФИО    : %-27s║%n", getFullName());
        System.out.printf("║  Email  : %-27s║%n", getEmail());
        System.out.printf("║  Тел.   : %-27s║%n", getPhone());
        System.out.printf("║  Возраст: %-27s║%n", age + " лет");
        System.out.println("╚══════════════════════════════════════╝");
        if (!medicalHistory.isEmpty()) {
            System.out.println("  История болезней:");
            medicalHistory.forEach(h -> System.out.println("   • " + h));
        }
    }

    public void addMedicalRecord(String record) {
        medicalHistory.add(record);
    }

    public List<String> getMedicalHistory() { return medicalHistory; }
    public int getAge()                      { return age; }
    public void setAge(int age)              { this.age = age; }
}
