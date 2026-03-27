package model;

/**
 * Абстрактный класс Person — базовая сущность системы.
 * Демонстрирует: АБСТРАКЦИЮ и ИНКАПСУЛЯЦИЮ.
 */
public abstract class Person {

    // ИНКАПСУЛЯЦИЯ: поля закрыты, доступ через геттеры/сеттеры
    private String id;
    private String fullName;
    private String email;
    private String phone;

    public Person(String id, String fullName, String email, String phone) {
        this.id       = id;
        this.fullName = fullName;
        this.email    = email;
        this.phone    = phone;
    }

    // АБСТРАКЦИЯ: каждый потомок обязан определить свою роль
    public abstract String getRole();

    // АБСТРАКЦИЯ: вывод информации — реализация у потомков
    public abstract void displayInfo();

    // ---- Геттеры и сеттеры (Инкапсуляция) ----
    public String getId()       { return id; }
    public String getFullName() { return fullName; }
    public String getEmail()    { return email; }
    public String getPhone()    { return phone; }

    public void setFullName(String fullName) { this.fullName = fullName; }
    public void setEmail(String email)       { this.email    = email; }
    public void setPhone(String phone)       { this.phone    = phone; }

    @Override
    public String toString() {
        return String.format("[%s] %s <%s>", getRole(), fullName, email);
    }
}
