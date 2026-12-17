package lab1;

public class StudentDemo {
    public static void main(String[] args) {
        Student student1 = new Student();
        student1.name = "Alice";
        student1.score = 85;

        Student student2 = new Student();
        student2.name = "sahapat";
        student2.score = 70;

        Student student3 = new Student();
        student3.name = "Theeraphong"; 
        student3.score = 60;

        String grade = student1.calculateGrade();
        String grade1 = student2.calculateGrade();
        String grade2 = student3.calculateGrade();
        System.out.println(student1.name + " : " + student1.score + " " + grade);
        System.out.println(student2.name + ":" + student2.score + " " + grade1);
        System.out.println(student3.name + ":" + student3.score + " " + grade2);
    }
}