import java.util.ArrayList;
import java.util.List;

class ResearchAssociate extends Employee {
    final String fieldOfStudy;
    final List<Institute> institutes = new ArrayList<>();

    ResearchAssociate(int ssNo, String name, String email, String field, Institute primary) {
        super(ssNo, name, email);
        fieldOfStudy = field;
        attach(primary);
    }

    void attach(Institute institute) {
        if (institute == null) throw new IllegalArgumentException("Нужна кафедра");
        if (!institutes.contains(institute)) institutes.add(institute);
    }

    @Override
    String info() {
        String result = super.info() + "  (" + fieldOfStudy + ")";
        for (Institute institute : institutes) result += "\n     Кафедра " + institute.name;
        return result;
    }
}
