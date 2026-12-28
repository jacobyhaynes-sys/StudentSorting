import java.util.ArrayList;

public class StudentSortTest {
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        String[] studentName = { "India", "Becky", "Fiona", "Charles", "Arnold", "Deku", "Jackal", "Garfield", "Echo",
                "Heath" };
        String[] studentAddress = { "434 Lover Rd", "222 Far Far Away Ln", "114 Dragon Tower Rd", "234 Dogbowl Rd",
                "345 Rhinohead Circle", "632 MyHero Circle", "999 Golden Circle", "467 Fat Cat Circle",
                "483 League Of Ln", "783 HaHa Ln" };

        ArrayList<Student> testStudents = new ArrayList<>();

        for (int i = 0; i < studentName.length; i++) {
            students.add(new Student(i, studentName[i], studentAddress[i]));
        }

        System.out.println("Student Sorting Program");
        System.out.println("-----------------------");
        System.out.println("Total Students: " + students.size());
        System.out.println();

        for (Student student : students) {
            System.out.println("Roll No: " + student.getRollno());
            System.out.println("Name: " + student.getName());
            System.out.println("Address: " + student.getAddress());
            System.out.println();
        }

        NameComparator nameComparator = new NameComparator();
        int result_0 = nameComparator.compare(students.get(0), students.get(1));
        int result_1 = nameComparator.compare(students.get(1), students.get(0));
        int result_2 = nameComparator.compare(students.get(0), students.get(0));

        RollNoComparator noComparator = new RollNoComparator();
        int resultrN0 = noComparator.compare(students.get(0), students.get(1));
        int resultrN1 = noComparator.compare(students.get(1), students.get(0));
        int resultrN2 = noComparator.compare(students.get(0), students.get(0));

        System.out.println("Name Comparator Tests");
        System.out.println("---------------------");
        System.out.println(students.get(0).getName() + " vs " + students.get(1).getName() + ": " + result_0);
        System.out.println(students.get(1).getName() + " vs " + students.get(0).getName() + ": " + result_1);
        System.out.println(students.get(0).getName() + " vs " + students.get(0).getName() + ": " + result_2);

        System.out.println();

        System.out.println("RollNo Comparator Test");
        System.out.println("----------------------");
        System.out.println(students.get(0).getRollno() + " vs " + students.get(1).getRollno() + ": " + resultrN0);
        System.out.println(students.get(1).getRollno() + " vs " + students.get(0).getRollno() + ": " + resultrN1);
        System.out.println(students.get(0).getRollno() + " vs " + students.get(0).getRollno() + ": " + resultrN2);

        System.out.println();

        System.out.println("Students Sort by Name");
        System.out.println("---------------------");
        SelectionSort.selectionSort(students, nameComparator);
        for (Student student : students) {
            System.out.println("Roll No: " + student.getRollno());
            System.out.println("Name: " + student.getName());
            System.out.println("Address: " + student.getAddress());
            System.out.println();
        }

        System.out.println();

        System.out.println("Students Sort by Roll Number");
        System.out.println("----------------------------");
        SelectionSort.selectionSort(students, noComparator);
        for (Student student : students) {
            System.out.println("Roll No: " + student.getRollno());
            System.out.println("Name: " + student.getName());
            System.out.println("Address: " + student.getAddress());
            System.out.println();
        }

        System.out.println("Empty List Test");
        System.out.println("----------------");
        SelectionSort.selectionSort(testStudents, nameComparator);

        if (testStudents.size() == 0) {
            System.out.println("PASS");
        } else {
            System.out.println("FAIL");
        }
        System.out.println();

        testStudents.clear();
        System.out.println("Single Element Test");
        System.out.println("----------------");
        testStudents.add(new Student(0, "Rob", "456 Brokeback Ln"));
        SelectionSort.selectionSort(testStudents, nameComparator);

        if (testStudents.size() == 1 && testStudents.get(0).getName().equals("Rob")
                && testStudents.get(0).getRollno() == 0) {
            System.out.println("PASS");
        } else {
            System.out.println("FAIL");
        }
        System.out.println();

        testStudents.clear();
        System.out.println("Already Sorted List");
        System.out.println("----------------");
        testStudents.add(new Student(0, "Bob", "456 Brokeback Ln"));
        testStudents.add(new Student(1, "Rob", "453 Brokeback Ln"));
        testStudents.add(new Student(2, "Tom", "455 Brokeback Ln"));
        SelectionSort.selectionSort(testStudents, nameComparator);

        if (testStudents.size() == 3 && testStudents.get(0).getName().equals("Bob")
                && testStudents.get(1).getName().equals("Rob")
                && testStudents.get(2).getName().equals("Tom")
                && testStudents.get(0).getRollno() == 0
                && testStudents.get(1).getRollno() == 1
                && testStudents.get(2).getRollno() == 2) {
            System.out.println("PASS");
        } else {
            System.out.println("FAIL");
        }
        System.out.println();

        testStudents.clear();
        System.out.println("Reverse Sorted List");
        System.out.println("----------------");
        testStudents.add(new Student(0, "Tom", "456 Brokeback Ln"));
        testStudents.add(new Student(1, "Rob", "453 Brokeback Ln"));
        testStudents.add(new Student(2, "Bob", "455 Brokeback Ln"));
        SelectionSort.selectionSort(testStudents, nameComparator);

        if (testStudents.size() == 3 && testStudents.get(0).getName().equals("Bob")
                && testStudents.get(1).getName().equals("Rob")
                && testStudents.get(2).getName().equals("Tom")
                && testStudents.get(0).getRollno() == 2
                && testStudents.get(1).getRollno() == 1
                && testStudents.get(2).getRollno() == 0) {
            System.out.println("PASS");
        } else {
            System.out.println("FAIL");
        }
        System.out.println();

        testStudents.clear();
        System.out.println("Duplicate Sorted List");
        System.out.println("----------------");
        testStudents.add(new Student(0, "Rob", "456 Brokeback Ln"));
        testStudents.add(new Student(1, "Bob", "453 Brokeback Ln"));
        testStudents.add(new Student(2, "Rob", "455 Brokeback Ln"));
        SelectionSort.selectionSort(testStudents, nameComparator);

        if (testStudents.size() == 3 && testStudents.get(0).getName().equals("Bob")
                && testStudents.get(1).getName().equals("Rob")
                && testStudents.get(2).getName().equals("Rob")
                && testStudents.get(0).getRollno() == 1
                && testStudents.get(1).getRollno() == 0
                && testStudents.get(2).getRollno() == 2) {
            System.out.println("PASS");
        } else {
            System.out.println("FAIL");
        }
        System.out.println();
    }
}