package School_MoneyManagement;

//This class is responsible for keeping the track on
//Student's name, id, grade, total fees, fees paid.
public class Student {
    private int id;
    private String name;
    private int grade;
    private int feesPaid;
    private int feesTotal;

    //constructor to initialize student object
    //fees paid initially is 0
    //total fees=$30,000
    public Student(int id, String name, int grade){
        this.feesPaid=0;
        this.feesTotal=30000;
        this.id=id;
        this.name=name;
        this.grade=grade;
    }

    public int getFeesTotal() {
        return feesTotal;
    }

    public int getFessPaid() {
        return feesPaid;
    }

    public int getGrade() {
        return grade;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    //NO alteration in student's name, id, and totalFees.
    //set the grade
    public void setGrade(int grade){
        this.grade=grade;
    }

    //

    /**
     * this method will keep adding the fees paid by student
     *keep updating the feesPaid.
     * @param fees amount of fees student pays everytime
     */
    public void payfees(int fees){
        feesPaid=feesPaid+fees;
        School.updateTotalMoneyEarned(feesPaid);

    }

    public int getRemainingFees(){
        return feesTotal-feesPaid;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", grade=" + grade +
                ", feesPaid $=" + feesPaid +
                ", feesTotal $=" + feesTotal +
                '}';
    }
}
