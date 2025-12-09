//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public static void main(String[] args) {

         //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    Student amit = new Student(18,"amit");
    Student amit2 = new Student(8,"amit");
    Student sumit = new Student(15,"sumit");
    Student savita = new Student(5, "savita");

    List<Student> students = new ArrayList<Student>();
    students.add(amit);
    students.add(amit2);
    students.add(sumit);
    students.add(savita);



    List<Student> sortedStudents = students.stream().sorted(Comparator.comparing(Student::getName).thenComparing(Student::getAge)).toList();

    sortedStudents.forEach(x-> System.out.println(x.getName()+":"+x.getAge()));

    List<Student> sortedStudents2 = students.stream().collect(Collectors.groupingBy(Student::getAge, Collectors.collectingAndThen(
            Collectors.toList(),
            list -> list.stream().sorted(Compartor.comparing()))))

}

public static void someMethod(){
    System.out.println("hi");
};

