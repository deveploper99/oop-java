package org.rtxrassel.poli;

import java.util.ArrayList;

public class Department {

    private String name;
    private ArrayList<Student> students = new ArrayList<>();
    private ArrayList<Teacher> teachers = new ArrayList<>();

    public Department(String name){
        this.name = name;
    }

    public void addStudent(Student student){
        students.add(student);
    }

    public void addTeacher(Teacher teacher){
        teachers.add(teacher);
    }

    public void getAllStudent(){
//        for (Student s :students){
//            s.displayInfo();
//            System.out.println("==============================");
//        }

        for (int i = 0; i<students.size();i++){
            students.get(i).displayInfo();
            System.out.println("==================================");
        }
    }


    public void getAllTeacher(){
//        for (Teacher t : teachers){
//            t.displayInfo();
//            System.out.println("==================================");
//        }

        for (int i=0; i<students.size(); i++){
            students.get(i).displayInfo();
            System.out.println("==================================");
        }
    }
}
