package org.rtxrassel.poli;

public abstract class Person {
    protected String name;
    protected int id;
    protected String department;

    public Person(String name,int id,String department){
        this.name = name;
        this.id = id;
        this.department = department;
    }

    public String getName(){
        return name;
    }

    public int getId(){
        return id;
    }

    public String getDepartment(){
        return department;
    }

    public abstract void displayInfo();
}
