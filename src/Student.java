public class Student {
    private String name;
    private int rollNo;
    private String course;
    private double marks;
     public Student (String name,int rollNO,String course,double marks) {
         this.name = name;
         this.rollNO = rollNO;
         this.course = course;
         this.marks = marks;
     }
     public String toString(){
         return "Name:"+name+",RollNO:"+rollno+",Course:"+course+",Marks:"+marks;
     }
}