import java.util.ArrayList;
import java.util.List;

class Lecturer extends ResearchAssociate {
    final List<Course> courses = new ArrayList<>();

    Lecturer(int ssNo, String name, String email, String field, Institute primary, Course first) {
        super(ssNo, name, email, field, primary);
        teach(first);
    }

    void teach(Course course) {
        if (courses.contains(course)) throw new IllegalArgumentException("Курс уже назначен");
        courses.add(course);
    }

    @Override
    String info() {
        String result = super.info();
        for (Course course : courses) result += "\n     " + course.info();
        return result;
    }
}
