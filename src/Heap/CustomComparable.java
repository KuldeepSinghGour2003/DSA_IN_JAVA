package Heap;

import java.util.Arrays;

class Student implements Comparable<Student>{
     String name ;
     int rno;
double cgpa;
    public Student(String name,int rno,double cgpa) {
        this.name = name;
        this.rno = rno;
        this.cgpa = cgpa;
    }
    public int compareTo(Student s){
        return Double.compare(this.cgpa,s.cgpa);
    }
}
public class CustomComparable {
    public static void main(String[] args) {
        Student s1 = new Student("Gopal",90,8.4);
        Student s2 = new Student("Mohan",81,8.7);
        Student s3 = new Student("Anuj",88,8.8);
        Student s4 = new Student("Amit",99,8.5);
        Student s5 = new Student("Rohan",109,9.5);
        Student []arr = {s1,s2,s3,s4,s5};
        Arrays.sort(arr);
        for(Student s : arr) {
            System.out.println(s.name + " " +s.rno+" "+s.cgpa);
        }
    }
}
