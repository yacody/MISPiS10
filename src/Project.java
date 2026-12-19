import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;

class Project {
    final String name;
    final LocalDate start;
    final LocalDate end;
    final List<Participation> members = new ArrayList<>();

    Project(String name, LocalDate start, LocalDate end, ResearchAssociate lead, int hours) {
        if (end.isBefore(start)) throw new IllegalArgumentException("Проверьте даты проекта");
        this.name = name;
        this.start = start;
        this.end = end;
        addMember(lead, hours);
    }

    void addMember(ResearchAssociate researcher, int hours) {
        for (Participation member : members) {
            if (member.researcher == researcher)
                throw new IllegalArgumentException("Сотрудник уже участвует в проекте");
        }
        members.add(new Participation(researcher, hours));
    }

    String info() {
        String result = name + " (" + start + " — " + end + ")";
        for (Participation member : members)
            result += "\n  " + member.researcher.name + " — " + member.hours + " ч";
        return result;
    }
}
