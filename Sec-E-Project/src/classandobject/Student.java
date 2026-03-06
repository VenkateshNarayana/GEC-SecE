/*
Author :
Date   : 31-01-26
Classes and Objects
*/
public class Student {
    public int rollNo;
    public String name;
    public float mark;
    public String gender;
    public String courseName;
    private float parentIncome;
    public byte age;

    Student(int rollno, String name, float mark, String gender, String courseName, int age) {
        this.rollno = rollno;
        this.name = name;
        this.mark = mark;
        this.gender = gender;
        this.courseName = courseName;
        this.age = age;
    }

    public void displayDetails() {
        System.out.println("Roll no: " + rollNo);
        System.out.println("Name   :  " + name);
        System.out.println("Age    : " + age);
        System.out.println("Gender :" + gender);
        System.out.println("Branch :" + courseName);
    }

}
