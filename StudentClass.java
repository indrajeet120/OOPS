package OOPS;

public class StudentClass {
   
    public static void main(String[] args) {
        // Student x = new Student();   ///declaration
        // x.name = "indrajeet yadav";    // x is object
        // x.rno = 123;
        // x.percent = 90.4;

        // System.out.println(x.name);
        //  System.out.println(x.percent);
        //   System.out.println(x.rno);


        //for getter and setter--
        // Student s1 = new Student();
        // s1.name = "indra";
        // s1.percent = 90;
       //System.out.println( s1.getRno());//gettter

    //    s1.setRno(30);  //setter
    //    System.out.println(s1.getRno()); 
        


    //constructor ----
    Student s1 = new Student("indrajeet", 90, 90.8);
    System.out.println(s1.name);
    System.out.println(s1.rno);
    System.out.println(s1.percent);

    }
}
