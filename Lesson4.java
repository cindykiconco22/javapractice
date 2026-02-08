public class Lesson4 {
    public static void main(String[] args){
        //MULTIDIMENSIONAL ARRAYS
        //An array that contains arrays

        String [][] names = {{"Cindy", "Malcolm"}, {"Speed","Adam"}};
        var first_element = names [0][0];
        System.out.println(first_element);

        var last_element = names[1][1];
        System.out.println(last_element);

        int[][]myNumbers = {{1,2,3,4,5}, {6,7,8,9,10},{11,12,13,14,15}};

        //looping through this multidimensional array to print all levels.
        for (int i = 0; i < 3; i++){
           // for (int j = 0; j < myNumbers[i].length; j++) {
              //  System.out.println(myNumbers[i][j]);
               for (int elements = 0; elements < myNumbers[i].length ; elements++) {System.out.println(myNumbers[i][elements]);
                
                 //WHY WE ADD [i] in the second loop: to access each and every individual element in the brackets, instead of just the arrays. in first loop only arrays were accesed, in second, we access each element.


               } 
            }

            //LISTEN ALL FIRST 3 ELEMENTS OF EACH ARRAY IN THE MULTIDIMENSIONAL ARRAY.

              

           // LIST ONLY THE LAST 3 ELEMENTS OF EACH ARRAY


           //FOR EACH LOOP
           String [] cars = {"truck","coupe", "hatchback"};
           for (var car: cars) {
            if (car == "coupe"){
                continue;
            }        System.out.println(car);
           }

          
        }
       
    }
    

