package OOPS;

public class Student {
 // creation of data types 
   // String name;
    //int rno;
  //  private int rno;    //same class ke andar use karte hain.
   // double percent;
        
  //  public int getRno(){  //getter
        //int rno= 20;
     //   return rno ;
    //}

  //  public void setRno(int Roll){ //setter
       //this.rno = rno;    //this use karte hai variable same karke   
     //  rno = Roll;
  //  }




// CONSTRUCTOR ----------------------------
    // ye same class name ka ek function hota hai jo ek hi line me saare attributes ko contain karta hai.
    //data type-
    String name;
    int rno;
    double percent;
    
    public Student(String naam, int roll, double per){
           name = naam;
           rno = roll;
           percent = per;
    }
}
