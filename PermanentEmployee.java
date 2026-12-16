public class PermanentEmployee extends Employee {
    private double bonus;

    public PermanentEmployee(int id, String name, String department,
                             double salary, double bonus) {
        super(id, name, department, salary);
        setBonus(bonus);
    }

    public double getBonus() { return bonus; }

    public void setBonus(double bonus) {
        if (bonus < 0) throw new IllegalArgumentException("Bonus cannot be negative.");
        this.bonus = bonus;
    }

    @Override
    public double calculateSalary() {
        return getSalary() + bonus;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Type: Permanent | Bonus: %.2f", bonus);
    }
}
