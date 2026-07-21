public class IndividualContributor extends Employee {
    public IndividualContributor(String name, double salary) {
        super(name, salary);
    }

    public double getTotalSalary() {
        return salary;
    }

    public int getTeamSize() {
        return 1;
    }
}
