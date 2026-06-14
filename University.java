package practice3;

public class University {
    static String universityName = "Oxford";
    final int studentID;
    String studentName;

    University(int someStudentID, String someStudentName){
        this.studentID = someStudentID;
        this.studentName = someStudentName;
    }
    static void changeUniversityName(String newUniversityName){
        universityName = newUniversityName;
    }
    String getStudentName(){
        return this.studentName;
    }
    void printStudentInfo(){
        System.out.println("Имя студента " + this.studentName + ", ID " + this.studentID + ", учится в " + universityName);
    }
}
