class AdministrativeEmployee extends Employee {
    AdministrativeEmployee(int ssNo, String name, String email) {
        super(ssNo, name, email);
    }

    @Override
    String info() {
        return super.info() + "  (администрация)";
    }
}
