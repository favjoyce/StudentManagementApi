package com.assignment.Student.Mangement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
@RestController
public class SchoolController {
  @Autowired
    Schooldb schooldb;

   @Autowired
    public SchoolController(Schooldb schooldb) {
        this.schooldb = schooldb;
    }
    @PostMapping("/CreateStudents")
    public void CreateStudents (@RequestBody School school){
     schooldb.getSchools().add(school);
        System.out.println("Student Created Sucessfully");
    }

    @GetMapping("/GetStudents")
    public ArrayList<School> GetStudents(){
      return schooldb.getSchools();
    }

    @PutMapping("/UpdateStudent/{index}")
    public String updateStudent(@PathVariable int index, @RequestBody School updatedStudent) {
        ArrayList<School> schools = schooldb.getSchools();

        if (index < 0 || index >= schools.size()) {
            return "Error: Student not found!";
        }

        schools.set(index, updatedStudent);
        return "Student updated successfully!";
    }

    @DeleteMapping("/DeleteStudent/{index}")
    public String deleteStudent(@PathVariable int index) {
        ArrayList<School> schools = schooldb.getSchools();

        if (index < 0 || index >= schools.size()) {
            return "Error: Student not found!";
        }

        schools.remove(index);
        return "Student deleted successfully!";
    }

}
