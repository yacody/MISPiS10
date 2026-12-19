import java.util.ArrayList;
import java.util.List;

class University {
    final String name;
    final List<Faculty> faculties = new ArrayList<>();
    final List<Employee> employees = new ArrayList<>();
    final List<Project> projects = new ArrayList<>();
    final List<Course> courses = new ArrayList<>();

    University(String name) {
        this.name = name;
    }

    int employeeCount() {
        return employees.size();
    }

    void register(Employee employee) {
        for (Employee other : employees)
            if (other.ssNo == employee.ssNo) throw new IllegalArgumentException("Код уже занят");
        employees.add(employee);
    }

    void addCourse(Course course) {
        for (Course other : courses)
            if (other.id == course.id) throw new IllegalArgumentException("Номер курса уже занят");
        courses.add(course);
    }

    Employee findEmployee(int code) {
        for (Employee e : employees)
            if (e.ssNo == code) return e;
        throw new IllegalArgumentException("Сотрудник не найден");
    }

    void enroll(int code, int number, int hours) {
        Employee e = findEmployee(code);
        if (!(e instanceof ResearchAssociate researcher))
            throw new IllegalArgumentException("Нужен научный сотрудник");
        if (number < 1 || number > projects.size())
            throw new IllegalArgumentException("Проект не найден");
        projects.get(number - 1).addMember(researcher, hours);
    }

    void assignCourse(int code, int id) {
        Employee e = findEmployee(code);
        if (!(e instanceof Lecturer lecturer))
            throw new IllegalArgumentException("Сотрудник не является преподавателем");
        for (Course course : courses) {
            if (course.id == id) {
                lecturer.teach(course);
                return;
            }
        }
        throw new IllegalArgumentException("Курс не найден");
    }
}
