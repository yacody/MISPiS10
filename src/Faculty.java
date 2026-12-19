import java.util.ArrayList;
import java.util.List;

class Faculty {
    final String name;
    final Employee dean;
    final List<Institute> institutes = new ArrayList<>();

    Faculty(String name, Employee dean, Institute first) {
        this.name = name;
        this.dean = dean;
        institutes.add(first);
    }
}
