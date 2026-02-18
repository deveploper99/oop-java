package org.rtxrassel;

import org.rtxrassel.poli.Department;
import org.rtxrassel.poli.Person;
import org.rtxrassel.poli.Student;
import org.rtxrassel.poli.Teacher;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

//        Student cst1 = new Computer("Rassel Hassan","Computer",34,"21-22",7,7500);
//        System.out.println("Student Name :"+cst1.getName());
//        System.out.println("Department Name :"+cst1.getDepartment());


//        Person person = new Student("Akbar Khan",234,"Cst",7,7500);
//        System.out.println("cst er student list"+person.displayInfo());


        //===========Enhanced For Loop==========

        int[] numbers = {23,55,454,232,64,67,43,64,};
        for(int n: numbers){
            System.out.println(n);

        }

        System.out.println("==============================");


        Department computer = new Department("Computer");
        Student s1 = new Student("Rassel Hassan",234,"Computer",7,5000);
        Student s2 = new Student("Rakib Hassan",34534,"Computer",7,5000);

        Teacher t1 = new Teacher("najir uddin",838,"Civil",45600);
        computer.addStudent(s1);
        computer.addStudent(s2);
        computer.addTeacher(t1);

        computer.getAllStudent();
        computer.getAllTeacher();




    }
}
