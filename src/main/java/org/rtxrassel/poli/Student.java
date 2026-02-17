package org.rtxrassel.poli;

public class Student extends Person{
    private int semister;
    private double semisterFee;

    public Student(String name, int id, String department,int semister,double semisterFee) {
        super(name, id, department);
        this.semister = semister;
        this.semisterFee = semisterFee;
    }

    public double calculateSemFee(){
        return semister*semisterFee;
    }

    @Override
    public void displayInfo() {

        System.out.println("Student Name: "+name);
        System.out.println("Department Name: "+department);
        System.out.println("ID: "+id);
        System.out.println("Semister: "+semister);
        System.out.println("Semister Fee: "+semisterFee);


    }
}
