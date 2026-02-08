public class Lesson2 {
    public static void main(String[] args) {
        int a = 10;
        float b = a;
        System.out.println(b);

        char c = 'A';
        int value = c;
        System.out.println(value);

       // double d = 9.7;
       // int i = (int) d;
        System.out.println(Math.round (9.7));

        //automatic type casting is from smaller data type to higher, vice versa for manual.

        //manual
        int value2 = 670;
        char c2 = (char)value2;
        System.out.println(c2);

        //string to int. this is conversion not direct casting
        String s = "123";
        int x = Integer.parseInt(s);
        System.out.println(x+1);

        //excerise
        //int to double
        int x1 = 7;
        double x2 = x1;
        System.out.println(x2);

        //double to int
        double price = 19.99;
        int price2 = (int)price;
        System.out.println(price2);

        //char to int
        char letter = 'C';
        int number = letter;
        System.out.println(number);

        //string to int + 5
        String age = "20";
        int age2 = Integer.parseInt(age);
        System.out.println(age2+5);

        //number to char
        int value3 = 68;
        char c3 = (char)value3;
        System.out.println(c3);

        //MATH FUNCTIONS
        Math.round(4.6); //5- rounds to the nearest integer
        Math.ceil(4.1); //5.0- rounds up (returns the smallest integer greater than or equal to x)
        Math.floor(4.9); //4.0- rounds down (returns the largest integer less than or equal to x)




        //STRINGS
        String greeting = "Hello World!";
      //  var length = greeting.length();
        var upper = greeting.toUpperCase();
        System.out.println(upper);

    }
}
