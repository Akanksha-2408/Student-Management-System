package com.Collection.Case_Study.Repository;

import com.Collection.Case_Study.Entity.Student;

import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;

public interface StudentRepo<ID extends Number> {

    public ConcurrentHashMap<Long, Student> RegisterStudent(); // returns queue of requests
    public void approveAdmission(); // returns list of approved requests
    public void printRejectList();
    public Student getStudentById();
    public Student updateMarks(Long id);
    public List<Student> getSortedListOfStudents(String criteria);  //by id, name, age, marks
    public Student getHighestMarks();
    public Student getLowestMarks();
    public float getAverageMarks();
    public List<Student> getTop3Students();
    public void studentData();

}
