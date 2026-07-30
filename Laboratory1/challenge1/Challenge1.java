import java.util.List;
import java.util.stream.Collectors;

public class Challenge1{
    public static void main(String[] args){
        List<Student> students = List.of(new Student("Juan Guillermo Leguizamón Rodríguez", 22, "juan.leguizamon-r@escuelaing.edu.co", "8th-semester"),
        new Student("Miguel Botero Aulestia", 22, "miguel.botero-a@escuelaing.edu.co", "8th-semester"));
        WelcomeMessage welcomeMessage = new WelcomeMessage(students);
        welcomeMessage.printMessage();
    }
}

class Student{

    private String studentName;
    private int studentAge;
    private String studentEmail;
    private String studentSemester;
     
    public Student(String studentName, int studentAge, String studentEmail, String studentSemester){
        this.studentName = studentName;
        this.studentAge = studentAge;
        this.studentEmail = studentEmail;
        this.studentSemester = studentSemester;
    }

    public String getStudentName(){
        return studentName;
    }

    public int getStudentAge(){
        return studentAge;
    }

    public String getStudentEmail(){
        return studentEmail;
    }

    public String getStudentSemester(){
        return studentSemester;
    }
}

class WelcomeMessage{

    private List<Student> students;

    public WelcomeMessage(List<Student> students){
        this.students = students;
    }

    public void printMessage(){

        String information = students.stream()
                .map(s -> s.getStudentName() + ", a " + s.getStudentSemester() + ", " + s.getStudentAge() + " years old")
                .collect(Collectors.joining(", \nand "));

        System.out.println("Hello and welcome!");
        System.out.println();
        System.out.println("We are " + information + ".");
        System.out.println();

        System.out.println("Our institutional emails are:");
        System.out.println();   

        String emails = students.stream()
                .map(s -> s.getStudentEmail())
                .collect(Collectors.joining("\n"));

        System.out.println(emails);
        
    }
}