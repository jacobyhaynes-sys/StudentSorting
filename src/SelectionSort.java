import java.util.ArrayList;
import java.util.Comparator;

public class SelectionSort {

    public static void selectionSort(ArrayList<Student> students, Comparator<Student> comparatorStudent) {
        for (int i = 0; i < students.size() - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < students.size(); j++) {
                int result = comparatorStudent.compare(students.get(j), students.get(minIndex));
                if (result < 0) {
                    minIndex = j;

                }

            }
            if (i != minIndex) {
                Student temp = students.get(i);
                students.set(i, students.get(minIndex));
                students.set(minIndex, temp);
            }
        }

    }

}
