public class lesson1 {

    public static void main(String[] args) {
        //
        var name = "Speeed";
       // String firstname = "Wasswa";
        int age = 29;
       // boolean present = true;
      //  double weight = 60.0d; //when defining float add d at end 
      //  float price = 12.00f; //when defining float add f at end

     //  int sum = result(12, 15);
       System.out.println(name + " " + age); // we use + to concatinate.
      

       //OPPERATORS 
       var x = 23;
       var y = 12;
    
       //x = ++x;// ++x instead of x++ for increment. //python = x++, javascript = x++
       System.out.println("the sum is" + " " + (x+y) ); //always put the sm is brackets

       //CONSTANTS/FINALS
      // final int minutesperhour = 60; //we use final instead of const to define constants.

       //TYPECASTING/CONVERSIONS
      
       double mydouble = 50.0;
       int myint = (int) mydouble;
       System.out.println(myint);
       
       int savings = 100;
       savings += 50; //good diff between oop and proceedurl progrmming because instead step by step exceution of this, we did it in a single line

      System.out.println((savings));

    }

    public static int result(int x,int y) {
        return x + y;
    }
}
