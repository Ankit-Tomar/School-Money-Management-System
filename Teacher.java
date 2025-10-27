package School_MoneyManagement;

/**
 * this class is responsible to keep track on
 * teachers name,id, and salary
 */
public class Teacher{
    private int id;
    private String name;
    private int salary;
    private int salaryEarned;

    public Teacher(int id, String name, int salary){
        this.id=id;
        this.name=name;
        this.salary=salary;
        this.salaryEarned=0;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public int getSalary() {
        return salary;
    }

    //salary can be updated in future
    public void setSalary(int salary) {
        this.salary = salary;
    }
    //adds to salary
    //deducts from total money earned by school
    public void recieveSalary(int salary){
        salaryEarned+=salary;
        School.updateTotalMoneySpent(salary);
    }

    @Override
    public String toString() {
        return "Teacher{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", salary=$" + salary +
                ", salaryEarned=$" + salaryEarned +
                '}';
    }
}
