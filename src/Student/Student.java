package Student;

public class Student{
        private int rollNumber;
        private String name;
        private String attendance;
        private String subject;
    public Student(){

    }

    public Student(int rollNumber, String name, String attendance, String subject) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.attendance = attendance;
        this.subject = subject;
    }

    public int getRollNumber() {
        return rollNumber;
    }
    public void setRollNumber(int rollNumber) {
        this.rollNumber = rollNumber;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getAttendance() {
        return attendance;
    }
    public void setAttendance(String attendance) {
        this.attendance = attendance;
    }
    public String getSubject() {
        return subject;
    }
    public void setSubject(String subject) {
        this.subject = subject;
    }

    @Override
    public String toString() {
        return "Roll: " + rollNumber + " | Name: " + name + " | Attendance: " + attendance + " | Subject: " + subject;
    }
    }



