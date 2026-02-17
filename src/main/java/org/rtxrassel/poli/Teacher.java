package org.rtxrassel.poli;

public class Teacher extends Person{

    private double salary;

    public Teacher(String name, int id, String department,double salary) {
        super(name, id, department);
        this.salary = salary;
    }

    @Override
    public void displayInfo() {
        System.out.println("Teacher Name: "+name);
        System.out.println("Teacher ID: "+id);
        System.out.println("Teacher Departmetn: "+department);
        System.out.println("Teacher Salary: "+salary);
    }
}
