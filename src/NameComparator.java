import java.util.Comparator; 

public class NameComparator implements Comparator<Student> {
   
    @Override
    public int compare(Student first, Student second){
        String studentName1 = first.getName();
        String studentName2 = second.getName();

       
        int result = studentName1.compareTo(studentName2);
        return result;
    }
}