package School_MoneyManagement;
import java.util.*;
//This class contains the teachers and students
public class School {
    private List<Teacher> teachers;
    private List<Student> students;
    private static int totalMoneyEarned;
    private static int totalMoneySpent;

    //object for school
    //implements teacher and students
    //using arraylist(so that they can be added or removed)
    public School(List<Teacher> teachers, List<Student> students) {
        this.totalMoneyEarned=0;
        this.totalMoneySpent=0;
        this.teachers = teachers;
        this.students = students;
    }

    //returns the list of teachers in the school
    //same for other getters with their respective tasks
    public List<Teacher> getTeachers() {
        return teachers;
    }

    //adds a teacher to the school
    public void addTeacher(Teacher teacher) {
        teachers.add(teacher);
    }

    public List<Student> getStudent() {
        return students;
    }

    public void addStudent(Student student) {
        students.add(student);
    }

    public int getTotalMoneyEarned() {
        return totalMoneyEarned;
    }

    public static void updateTotalMoneyEarned(int MoneyEarned) {
        totalMoneyEarned += MoneyEarned;
    }

    public int getTotalMoneySpent() {
        return totalMoneySpent;
    }

    //update the total money spent by school
    //i.e salary of teachers
    public static void updateTotalMoneySpent(int MoneySpent) {
        totalMoneyEarned -= MoneySpent;
    }
}
