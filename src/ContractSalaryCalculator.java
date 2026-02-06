public class ContractSalaryCalculator implements SalaryCalculator {

    @Override
    public double calculate(Employee employee) {
        return employee.getBaseSalary() * 1.1;
    }
}

