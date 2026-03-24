 public class Student{
        String name;
        int roll;
        double percentage;
        String schoolName = "KVSMP";
        private static int numberOfStudents;

         public Student(){
        
       }
       public static int getnumberOfStudents(){
        return numberOfStudents;
       }
    public Student(String name, int roll, double percentage){
        this.name = name;
        this.roll = roll;
        this.percentage = percentage;
        numberOfStudents++;
    }
}