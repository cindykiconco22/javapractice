public class Lesson3 {
    
    public static void main(String[] args) {
        
        //switch works like if else, just cleaner.
        int day = 4;
        switch (day) {
            case 1:
                System.out.println("This is Sunday");
                break;

            case 2:
                System.out.println("This is Monday");
                break;

            case 4: 
                System.out.println("This is Thursday");
                break;

            default:
               System.out.println("Wednesday");
        }


        // cant use switch with booleans.

        //ARRAYS
        String[] names = {"Cindy", "Malcolm", "Crystal"};
        int[] ages ={24, 17, 23};
        String[] cars = {"Benz", "Jeep", "Toyota"};

        //finding the index or location 
       // System.out.println(names[0]);
       // System.out.println(ages[1]);
       // System.out.println(cars[2]);

        //changing value of an item in the array
        names[1] = "Martin";
       // System.out.println(names[1]);

        cars[0] = "Volvo";
        cars[1] = "BMW";
        cars[2] = "Ford";

        //LOOPS

        //counting forward loops

        //break
       //for (int i = 0; i < names.length; i++) {
           //if (names[i] == "Martin") {
         //    break;
         //  }
       //System.out.println(names[i]);
       


        //continue
        for (int i = 0; i < names.length; i++) {
            if (names[i] == "Martin") {
                continue; //skips martin
            }
        System.out.println(names[i]);
        }




     //COUNTING BACKWARDS LOOPS
     for (int i = 2; i <= names.length; i--) {
            System.out.println(names[i]);
       }



       //WHILE LOOPS
       

       int c = 3;
       while (c >= 0) {
       System.out.println(c);
        c--;
        
       }

       //DO WHILE LOOP
       int j = 0;
       do {
        System.out.println(j);
        j++;
       }while (j<5);

       //for loop multiplying X2 
       for (int i = 0; i <= 12; i++) {
        System.out.println("2 * " + i + " = " + 2 * i);

         
       }

       int[] numbers2 = {1,2,3,4,5};
       int sum = 0;
       for (int i = 0; i < numbers2.length; i++) {
           sum += numbers2[i];   
       }  
      System.out.println(sum);

       for (int i = 1; i <= 2; i++){
          System.out.println("outer" + i);
            for (int d = 1; d<= 3; d++){
               System.out.println("inner" + d);

            }

        }

       }
        


    }

   
   

