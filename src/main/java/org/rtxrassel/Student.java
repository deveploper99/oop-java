package org.rtxrassel;

public abstract class Student {
    private String name;
    private String department;
    private int roll;
    private String session;
    private int semister;
    private double semisterFee;

//    abstract double getSemisterFee();
//    abstract double getSemister();
//
//




    public Student(String name,String department,int roll,String session, int semister, double semisterFee){
        this.name = name;
        this.department = department;
        this.roll = roll;
        this.session = session;
        this.semister = semister;
        this.semisterFee = semisterFee;
    }

    public String getName(){
        return name;
    }
    public String getDepartment(){
        return department;
    }
    public String getSession(){
        return session;
    }
    public int getRoll(){
        return roll;
    }
    public int getSemister(){
        return semister;
    }

    public double getSemisterFee(){
        return semisterFee;
    }


}
