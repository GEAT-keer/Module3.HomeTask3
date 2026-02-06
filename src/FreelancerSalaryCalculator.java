public class FreelancerSalaryCalculator implements SalaryCalculator {
    @Override
    public double calculate(Employee employee) {
        return employee.getBaseSalary() * 1.15;
    }
}
