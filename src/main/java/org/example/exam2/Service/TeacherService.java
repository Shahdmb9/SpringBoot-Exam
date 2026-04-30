package org.example.exam2.Service;


import lombok.RequiredArgsConstructor;
import org.example.exam2.Model.Student;
import org.example.exam2.Model.Teacher;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;


@Service
public class TeacherService {

    ArrayList<Teacher> teachers=new ArrayList<>();

    public ArrayList<Teacher> getTeachers(){
        return teachers;
    }

    public boolean addTeacher(Teacher teacher){
        for (Teacher t:teachers){
            if(t.getId().equals(teacher.getId()))
                return false;
        }
        teachers.add(teacher);
        return true;
    }

    public boolean updateTeacher(String id,Teacher teacher){
        for (int i = 0; i < teachers.size(); i++) {
            if(teachers.get(i).getId().equals(id)) {
                teachers.set(i, teacher);
                return true;
            }
        }
        return false;
    }

    public boolean deleteTeacher(String id){
        for (Teacher t:teachers){
            if(t.getId().equals(id)){
                teachers.remove(t);
                return true;
            }
        }
        return false;
    }

    public Teacher getTeacherById(String id){
        for (Teacher t:teachers){
            if(t.getId().equals(id)){
                return t;
            }
        }
        return null;
    }

    public ArrayList<Teacher> getTeachersBySalary(double salary){
        ArrayList<Teacher> teachersList=new ArrayList<>();
        for (Teacher t:teachers){
            if(t.getSalary()>=salary){
                teachersList.add(t);
            }
        }
        return teachersList;
    }

}
