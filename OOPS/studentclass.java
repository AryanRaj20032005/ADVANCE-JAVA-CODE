public class studentclass {
    public static void change(Student x){
         x.name = "Rohan";
    }
    public static void main(String[] args) {
        
        Student x = new Student();
        x.name = "Aryan";
        x.percent = 45.6;
       // x.roll = 45;
       // System.out.println(x.getroll());

       x.setroll(45);
       System.out.println(x.getroll());
    }
}
