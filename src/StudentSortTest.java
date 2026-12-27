import java.util.ArrayList;

public class StudentSortTest{
    public static void main (String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        //Student student = new Student(int rollNo, String name, String address);
        //student.add(student1);
        String [] studentName = {"India", "Becky", "Fiona", "Charles", "Arnold", "Deku", "Jackal", "Garfield", "Echo", "Heath"};
        String [] studentAddress = { "434 Lover Rd",  "222 Far Far Away Ln", "114 Dragon Tower Rd", "234 Dogbowl Rd", "345 Rhinohead Circle", "632 MyHero Circle", "999 Golden Circle",  "467 Fat Cat Circle", "483 League Of Ln", "783 HaHa Ln"};
        
        
        
        for(int i = 0; i < studentName.length; i++){
            students.add(new Student(i, studentName[i], studentAddress[i]));
          

            //students.add(new Student(1, studentName[1], studentAddress[1]));
            //students.add(new Student(2, studentName[2], studentAddress[2]));
            //students.add(new Student(3, studentName[3], studentAddress[3]));
            //students.add(new Student(4, studentName[4], studentAddress[4]));
            //students.add(new Student(5, studentName[5], studentAddress[5]));
            //students.add(new Student(6, studentName[6], studentAddress[6]));
            //students.add(new Student(7, studentName[7], studentAddress[7]));
            //students.add(new Student(8, studentName[8], studentAddress[8]));
            //students.add(new Student(9,studentName[9], studentAddress[9]));
        }
       
        System.out.println("Student Sorting Program");
        System.out.println("-----------------------");
        System.out.println("Total Students: " + students.size());
        System.out.println("");

        for(Student student: students){
            System.out.println("Roll No: " + student.getRollno());
            System.out.println("Name: " + student.getName());
            System.out.println("Address: " + student.getAddress());
            System.out.println("");
            
        }
        
        //System.out.println(students[]);
        //Student findStudent = students.get(0);
        //System.out.println(findStudent.getName());
        //System.out.println(students.get(0).getName());
    }
}