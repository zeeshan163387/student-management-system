package Student;

import java.util.ArrayList;
import java.util.Scanner;

public class management {
    Scanner sc;
    ArrayList s;
    public management(Scanner sc, ArrayList s){
        this.sc=sc;
        this.s=s;
    }
    public void addStudent(){
        int r=1;
        String n="s";
        String a="s";
        String sub="s";

        Student student= new Student(r,n,a,sub);
       s.add(student);
        System.out.println("student added\n");
    }
    public void show(){
        System.out.println(s);
    }
    public void update(){
        int r=2;
        String n="s";
        String a="d";
        String sub="f";

        Student student= new Student(r,n,a,sub);
        s.set(0,student);
        System.out.println("student updated\n");

    }
    public void delete(){
        s.remove(0);

        System.out.println("student deleteed\n");
    }






}