package com.vathsav.skill7.service;

import java.util.*;
import org.springframework.stereotype.Service;
import com.vathsav.skill7.model.Course;

@Service
public class CourseService {
private List<Course> courses = new ArrayList<>();

public Course addCourse(Course c){courses.add(c); return c;}
public List<Course> getAll(){return courses;}

public Course getById(int id){
return courses.stream().filter(c->c.getCourseId()==id).findFirst().orElse(null);
}

public Course update(int id, Course newCourse){
for(Course c: courses){
if(c.getCourseId()==id){
c.setTitle(newCourse.getTitle());
c.setDuration(newCourse.getDuration());
c.setFee(newCourse.getFee());
return c;
}}
return null;
}

public boolean delete(int id){
return courses.removeIf(c->c.getCourseId()==id);
}

public List<Course> search(String title){
List<Course> result = new ArrayList<>();
for(Course c: courses){
if(c.getTitle().toLowerCase().contains(title.toLowerCase())){
result.add(c);
}}
return result;
}
}