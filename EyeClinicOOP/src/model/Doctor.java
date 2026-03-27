package model;

/**
 * Класс Doctor — врач-офтальмолог.
 * Демонстрирует: НАСЛЕДОВАНИЕ от Person.
 */
public class Doctor extends Person {

    private String specialization;
    private int    experienceYears;
    private boolean available;

    public Doctor(String id, String fullName, String email,
                  String phone, String specialization, int experienceYears) {
        super(id, fullName, email, phone);
        this.specialization = specialization;
        this.experienceYears = experienceYears;
        this.available       = true;
    }

    // НАСЛЕДОВАНИЕ: реализуем абстрактные методы родителя
    @Override
    public String getRole() {
        return "Врач";
    }

    @Override
    public void displayInfo() {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║          ИНФОРМАЦИЯ О ВРАЧЕ          ║");
        System.out.println("╠══════════════════════════════════════╣");
        System.out.printf("║  ID        : %-25s║%n", getId());
        System.out.printf("║  ФИО       : %-25s║%n", getFullName());
        System.out.printf("║  Email     : %-25s║%n", getEmail());
        System.out.printf("║  Тел.      : %-25s║%n", getPhone());
        System.out.printf("║  Спец.     : %-25s║%n", specialization);
        System.out.printf("║  Опыт      : %-25s║%n", experienceYears + " лет");
        System.out.printf("║  Доступен  : %-25s║%n", available ? "Да ✓" : "Нет ✗");
        System.out.println("╚══════════════════════════════════════╝");
    }

    public String getSpecialization() { return specialization; }
    public int    getExperienceYears() { return experienceYears; }
    public boolean isAvailable()       { return available; }
    public void setAvailable(boolean v){ this.available = v; }
}
