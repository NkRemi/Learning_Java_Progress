public class Student {
    private double mark;
    private String studentName;

    public Student(double mark, String studentName){
        if(mark > 0 || mark <=100){
            this.mark = mark;
        }
        this.studentName = studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setMark(double mark) {
        this.mark = mark;
    }

    public double getMark() {
        return mark;
    }
    public String getGrade(){
        if(mark>90)
            return "A";
        else if(mark > 80)
            return "B";
        else if(mark > 70)
            return "C";
        else if(mark > 60)
            return "D";
        else if(mark > 50)
            return "E";
        else
            return "F";
    }
}
