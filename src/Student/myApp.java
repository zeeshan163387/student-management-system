package Student;

import java.util.ArrayList;
import java.util.Scanner;

public class myApp {
    public static void main(String[] args) {
        System.out.println("This is the Student Management System");
        Scanner sc=new Scanner(System.in);
        ArrayList<Student> students=new ArrayList<Student>();
        management m=new management(sc,students);
        m.addStudent();
        m.show();
        m.update();
        m.show();
        m.delete();
        m.show();



    }
}

