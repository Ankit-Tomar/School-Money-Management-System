package School_MoneyManagement;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Teacher Shruti = new Teacher(1,"Shruti", 900);
        Teacher Aditya = new Teacher(2,"Aditya",800);
        List<Teacher> TeacherList = new ArrayList<>();
        TeacherList.add(Shruti);
        TeacherList.add(Aditya);

        Student Aman = new Student(101, "Aman", 6);
        Student Daman = new Student(102, "Daman", 7);
        Student Naman = new Student(103, "Naman", 8);
        Student Chaman = new Student(104, "Chaman", 4);
        Student Sanam = new Student(105, "Sanam", 5);
        Student Taman = new Student(106, "Taman", 9);
        List<Student> StudentList = new ArrayList<>();
        StudentList.add(Aman);
        StudentList.add(Daman);
        StudentList.add(Chaman);
        StudentList.add(Naman);
        StudentList.add(Taman);
        StudentList.add(Sanam);

        School shs = new School(TeacherList,StudentList);
        Aman.payfees(10000);
        Daman.payfees(15000);
        Chaman.payfees(12500);
        Naman.payfees(17000);
        Taman.payfees(19000);
        Sanam.payfees(22000);
        System.out.println("SHS has earned $"+ shs.getTotalMoneyEarned());

        System.out.println("-----------Salary given to Teachers------");
        Aditya.recieveSalary(Aditya.getSalary());
        System.out.println("SHS has spent for Salary to "+ Aditya.getName()+", Now has $ "+ shs.getTotalMoneyEarned());
        Aditya.recieveSalary(Aditya.getSalary());
        System.out.println("SHS has spent for Salary to "+ Aditya.getName()+", Now has $ "+ shs.getTotalMoneyEarned());
        Shruti.recieveSalary((Shruti.getSalary()));
        System.out.println("SHS has spent for Salary to "+ Shruti.getName()+", Now has $ "+ shs.getTotalMoneyEarned());

        System.out.println(Aditya);
        System.out.println(Aman);
    }
}
