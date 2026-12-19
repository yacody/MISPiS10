import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    static University sample() {
        University u = new University("Университет");
        Institute it = new Institute("информационных систем", "ул. Учебная, 1");
        Institute math = new Institute("прикладной математики", "ул. Учебная, 2");
        Course db = new Course(101, "Базы данных", 4);
        Course stats = new Course(102, "Статистика", 2);
        u.addCourse(db);
        u.addCourse(stats);

        Lecturer anna = new Lecturer(11, "Анна Орлова", "anna@example.org", "Базы данных", it, db);
        Lecturer ivan = new Lecturer(12, "Иван Котов", "ivan@example.org", "Моделирование", math, stats);
        ResearchAssociate vera = new ResearchAssociate(13, "Вера Соколова", "vera@example.org", "Анализ данных", it);
        vera.attach(math);
        u.register(anna);
        u.register(ivan);
        u.register(vera);
        u.register(new AdministrativeEmployee(14, "Олег Белов", "oleg@example.org"));
        u.faculties.add(new Faculty("Информатика", anna, it));
        u.faculties.add(new Faculty("Математика", ivan, math));
        u.projects.add(new Project("Электронная библиотека", LocalDate.of(2026, 2, 1),
                LocalDate.of(2026, 12, 31), anna, 80));
        return u;
    }

    static int read(Scanner input, String prompt) {
        System.out.print(prompt + " > ");
        return Integer.parseInt(input.nextLine().trim());
    }

    static void structure(University u) {
        for (Faculty f : u.faculties) {
            System.out.println(f.name + ", декан — " + f.dean.name);
            for (Institute i : f.institutes)
                System.out.println("  Кафедра " + i.name + ", " + i.address);
        }
    }

    static void projects(University u) {
        for (int i = 0; i < u.projects.size(); i++)
            System.out.println((i + 1) + ". " + u.projects.get(i).info());
    }

    public static void main(String[] args) {
        System.setOut(new java.io.PrintStream(System.out, true, java.nio.charset.StandardCharsets.UTF_8));
        University u = sample();
        Scanner input = new Scanner(System.in);
        System.out.println("Университетская информационная система");
        System.out.println("1. Структура университета     4. Добавить участника проекта");
        System.out.println("2. Сотрудники и курсы         5. Назначить курс преподавателю");
        System.out.println("3. Проекты и часы             0. Выход");
        while (true) {
            try {
                switch (read(input, "Выбор")) {
                    case 0 -> { return; }
                    case 1 -> structure(u);
                    case 2 -> {
                        System.out.println("Сотрудников: " + u.employeeCount());
                        for (Employee e : u.employees) System.out.println(e.info());
                    }
                    case 3 -> projects(u);
                    case 4 -> {
                        int code = read(input, "Код сотрудника");
                        int number = read(input, "Номер проекта");
                        int hours = read(input, "Часы");
                        u.enroll(code, number, hours);
                        System.out.println("Участник добавлен");
                        projects(u);
                    }
                    case 5 -> {
                        for (Course c : u.courses) System.out.println(c.info());
                        int code = read(input, "Код преподавателя");
                        u.assignCourse(code, read(input, "Номер курса"));
                        System.out.println(u.findEmployee(code).info());
                    }
                    default -> System.out.println("Выберите пункт от 0 до 5");
                }
            } catch (NumberFormatException e) {
                System.out.println("Введите целое число");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            } catch (java.util.NoSuchElementException e) {
                return;
            }
        }
    }
}
