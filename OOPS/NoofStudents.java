public class NoofStudents {
    public static void main(String[] args){
        System.out.println(Student.getnumberOfStudents());
        Student s1 = new Student("Aryan",65,98.9);
        Student s2 = new Student("kishav",76,98.6);
        Student s3 = new Student("kesri",75,91.6);
        System.out.println(s1.getnumberOfStudents());
        System.out.println(s2.getnumberOfStudents());
        System.out.println(s3.getnumberOfStudents());
    }
}

