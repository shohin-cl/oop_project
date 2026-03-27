Eye Clinic AI — Консольное приложение на Java
==============================================

СТРУКТУРА:
  src/
    Main.java                    — точка входа
    model/
      Person.java                — абстрактный класс (Абстракция + Инкапсуляция)
      Patient.java               — пациент (Наследование)
      Doctor.java                — врач (Наследование)
      EyeDisease.java            — перечисление болезней
      DiagnosisResult.java       — результат ИИ (Инкапсуляция)
      Appointment.java           — запись к врачу
    service/
      AIAnalyzer.java            — интерфейс (Полиморфизм)
      RuleBasedAnalyzer.java     — реализация #1 (Полиморфизм)
      MLAnalyzer.java            — реализация #2 (Полиморфизм)
      ClinicService.java         — сервисный слой
    util/
      ConsoleUI.java             — консольное меню

ЗАПУСК (Linux/Mac):
  ./compile_and_run.sh

ЗАПУСК (Windows):
  mkdir out
  dir /s /b src\*.java > sources.txt
  javac -d out @sources.txt
  java -cp out Main

ЗАПУСК (IntelliJ IDEA):
  1. Открыть папку EyeClinicOOP как проект
  2. ПКМ на папку src → Mark Directory as → Sources Root
  3. Открыть Main.java → нажать Run ▶
