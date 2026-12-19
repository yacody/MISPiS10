abstract class Employee {
    final int ssNo;
    final String name;
    final String email;

    Employee(int ssNo, String name, String email) {
        this.ssNo = ssNo;
        this.name = name;
        this.email = email;
    }

    String info() {
        return ssNo + "  " + name + "  " + email;
    }
}
