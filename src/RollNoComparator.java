import java.util.Comparator;

public class RollNoComparator implements Comparator<Student> {
   
    @Override
    public int compare(Student first, Student second){
        int rollNumber1 = first.getRollno();
        int rollNumber2 = second.getRollno();

        int result = Integer.compare(rollNumber1, rollNumber2);
        return result;
    }

}