package com.assignment.Student.Mangement;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
@Component
public class Schooldb {
    private ArrayList<School> schools =new ArrayList<>();
    public ArrayList<School> getSchools(){
        return this.schools;
    }

}

