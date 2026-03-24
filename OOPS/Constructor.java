public class Constructor {
    public static class Student{
        String name;
        int roll;
        double percentage;
        final  String schoolName = "KVSMP";

         public Student(){
        
       }

    public Student(String name, int roll, double percentage){
        this.name = name;
        this.roll = roll;
        this.percentage = percentage;
    } 
}
        public static void main(String[] args){
        Student s1 = new Student();
        s1.name = "Aryan";
        s1.roll = 56;
        s1.percentage = 43.4;
        //  s1.schoolName="DAV";
        System.out.println(s1.schoolName);
        // System.out.println(s1.name);
        // System.out.println(s1.roll);
        // System.out.println(s1.percentage);
        Student s2 = new Student("raj",67,55.5);
        // System.out.println(s2.name);
        // System.out.println(s2.roll);
        // System.out.println(s2.percentage);



    }
}
