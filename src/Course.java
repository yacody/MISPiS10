class Course {
    final int id;
    final String name;
    final double weeklyHours;

    Course(int id, String name, double weeklyHours) {
        if (weeklyHours <= 0) throw new IllegalArgumentException("Проверьте часы курса");
        this.id = id;
        this.name = name;
        this.weeklyHours = weeklyHours;
    }

    String info() {
        return id + "  " + name + " (" + weeklyHours + " ч/нед.)";
    }
}
