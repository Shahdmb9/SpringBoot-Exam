package org.example.exam2.Service;


import org.example.exam2.Model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class StudentService {

    ArrayList<Student> students=new ArrayList<>();

    public ArrayList<Student> getStudents(){
        return students;
    }

    public boolean addStudent(Student student){
        for (Student s:students){
            if(s.getId().equals(student.getId()))
                return false;
        }
        students.add(student);
        return true;
    }

    public boolean updateStudent(String id,Student student){
        for (int i = 0; i < students.size(); i++) {
            if(students.get(i).getId().equals(id)) {
                students.set(i, student);
                return true;
            }
        }
        return false;
    }

    public boolean deleteStudent(String id){
        for (Student s:students){
            if(s.getId().equals(id)){
                students.remove(s);
                return true;
            }
        }
        return false;
    }

    public Student getStudentByName(String name){
        for (Student s:students){
            if(s.getName().equals(name)){
                return s;
            }
        }
        return null;
    }

    public ArrayList<Student> getStudentsByMajor(String major){
        ArrayList<Student> studentsMajor=new ArrayList<>();
        for (Student s:students){
            if(s.getMajor().equals(major)){
                studentsMajor.add(s);
            }
        }
        return studentsMajor;
    }


}
