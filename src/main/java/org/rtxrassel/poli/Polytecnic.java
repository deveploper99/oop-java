package org.rtxrassel.poli;

import java.util.ArrayList;

public class Polytecnic {
    private String name;
    private ArrayList<Department> departments = new ArrayList<>();

    public Polytecnic(String name){
        this.name = name;
    }

    public void addDepartment(Department dept){
        departments.add(dept);

    }
}
