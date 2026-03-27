package model;

/**
 * Перечисление болезней глаз — для ИИ-диагностики.
 */
public enum EyeDisease {
    GLAUCOMA    ("Глаукома",          "Повреждение зрительного нерва",           "Высокое ВГД"),
    CATARACT    ("Катаракта",         "Помутнение хрусталика",                   "Снижение остроты зрения"),
    DIABETIC_RET("Диабетическая ретинопатия","Поражение сосудов сетчатки",      "Размытость, тёмные пятна"),
    MACULAR_DEG ("Макулярная дегенерация", "Поражение центра сетчатки",         "Потеря центрального зрения"),
    CONJUNCTIVITIS("Конъюнктивит",   "Воспаление слизистой оболочки глаза",     "Покраснение, выделения"),
    HEALTHY     ("Здоров",           "Патологий не выявлено",                   "—");

    private final String name;
    private final String description;
    private final String mainSymptom;

    EyeDisease(String name, String description, String mainSymptom) {
        this.name        = name;
        this.description = description;
        this.mainSymptom = mainSymptom;
    }

    public String getName()       { return name; }
    public String getDescription(){ return description; }
    public String getMainSymptom(){ return mainSymptom; }

    @Override
    public String toString() { return name; }
}
