public class ContractEmployee extends Employee {
    private int contractDurationMonths;

    public ContractEmployee(int id, String name, String department,
                            double salary, int contractDurationMonths) {
        super(id, name, department, salary);
        setContractDurationMonths(contractDurationMonths);
    }

    public int getContractDurationMonths() { return contractDurationMonths; }

    public void setContractDurationMonths(int months) {
        if (months <= 0)
            throw new IllegalArgumentException("Contract duration must be positive.");
        this.contractDurationMonths = months;
    }

    @Override
    public double calculateSalary() {
        return getSalary();
    }

    @Override
    public String toString() {
        return super.toString() + " | Type: Contract | Duration: "
                + contractDurationMonths + " months";
    }
}
