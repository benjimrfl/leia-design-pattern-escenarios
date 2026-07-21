public class Manager extends Employee {
    private List<Employee> reports = new ArrayList<>();

    public Manager(String name, double salary) {
        super(name, salary);
    }

    public void addReport(Employee employee) {
        reports.add(employee);
    }

    public double getTotalSalary() {
        double total = salary;
        for (Employee report : reports) {
            total += report.getTotalSalary();
        }
        return total;
    }

    public int getTeamSize() {
        int size = 1;
        for (Employee report : reports) {
            size += report.getTeamSize();
        }
        return size;
    }
}
