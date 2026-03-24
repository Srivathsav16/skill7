package com.vathsav.skill7.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import com.vathsav.skill7.model.Course;
import com.vathsav.skill7.service.CourseService;

@RestController
@RequestMapping("/courses")
public class CourseController {

@Autowired
private CourseService service;

@PostMapping
public ResponseEntity<?> add(@RequestBody Course c){
return new ResponseEntity<>(service.addCourse(c), HttpStatus.CREATED);
}

@GetMapping
public ResponseEntity<List<Course>> getAll(){
return ResponseEntity.ok(service.getAll());
}

@GetMapping("/{id}")
public ResponseEntity<?> getById(@PathVariable int id){
Course c = service.getById(id);
if(c==null) return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Course not found");
return ResponseEntity.ok(c);
}

@PutMapping("/{id}")
public ResponseEntity<?> update(@PathVariable int id,@RequestBody Course c){
Course updated = service.update(id,c);
if(updated==null) return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Course not found");
return ResponseEntity.ok(updated);
}

@DeleteMapping("/{id}")
public ResponseEntity<?> delete(@PathVariable int id){
boolean deleted = service.delete(id);
if(!deleted) return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Course not found");
return ResponseEntity.ok("Deleted successfully");
}

@GetMapping("/search/{title}")
public ResponseEntity<List<Course>> search(@PathVariable String title){
return ResponseEntity.ok(service.search(title));
}
}