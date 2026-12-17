package lab1;

// class
class Student {
    // Attribute
    String name;
    double score;
 
    // metthod
    String calculateGrade() {
        if (score >= 80) {
            return "A";
        } else if (score >= 70) {
            return "B";
        } else if (score > 60) {
            return "C";
        } else if (score >= 50) {
            return "D";
        } else {
            return "F";
        }
    }
}