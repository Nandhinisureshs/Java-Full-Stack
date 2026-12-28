public class School {
    private int bench;
    private int numberOfStudents;
    private String studentName;

    School(String studentName, int numberOfStudents) {
        this.studentName = studentName;
        this.numberOfStudents = numberOfStudents;
    }

    public void benchavailable() {
        bench = 10;//assuming there are 10 benches
    }

    public void benchnotavailable() {
        bench = 0;//assuming there are no benches available
    }

    public int getNumerOfStudents() {
        return numberOfStudents;
    }
    
}
