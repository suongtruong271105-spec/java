/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.student;

import java.util.ArrayList;

/**
 *
 * @author admin
 */
public class Student {
    public String name;
    public String id;
    
    @Override
    public String toString() {
        return "Student{" + "name=" + name + ", id=" + id + '}';
    }

    public Student(String name, String id) {
        this.name = name;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
    
    

    public static void main(String[] args) {
        Student st1 =new Student("nguyen thu chim","hgdh64");
        Student st2 =new Student("truong nguyen","hvj34");
        Student st3 =new Student("nguyen mai anh","jhf67");
        Student st4 =new Student("li du du","jls36");
        Student st5 =new Student("banh trang","obj47");
        ArrayList<Student> arr= new ArrayList();
        arr.add(st1);
        arr.add(st2);
        arr.add(st3);
        arr.add(st4);
        arr.add(st5);
        
   
    System.out.println("check" + arr);
    for(int i=0;i<arr.size();i++){
        if(arr.get(i).getName().startsWith("nguyen")){
            System.out.println(arr.get(i));
        } 
    }
  
}
}


