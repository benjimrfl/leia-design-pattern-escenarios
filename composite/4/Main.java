public class Main {
    public static void main(String[] args) {
        Manager ceo = new Manager("Elena Vidal", 120000);
        Manager engManager = new Manager("Tom Reyes", 90000);
        engManager.addReport(new IndividualContributor("Dev A", 60000));
        engManager.addReport(new IndividualContributor("Dev B", 62000));
        ceo.addReport(engManager);
        ceo.addReport(new IndividualContributor("Assistant", 40000));

        System.out.println("Total payroll: " + ceo.getTotalSalary());
        System.out.println("Total headcount: " + ceo.getTeamSize());
    }
} // HR wants org charts with arbitrary depth, where payroll totals and headcounts must be computed the same way regardless of how deep a manager's reporting line goes.
