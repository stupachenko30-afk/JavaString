public class MainStringMethodsLesson10 {

    public static void main(String[] args) {
        String s = "  hello world   ";
       // s = "bye";
        // immutable
        //s = s.toUpperCase(); фльтернатива String s1 = s.toUpperCase();
//        String s1 = s.toUpperCase();
//        System.out.println(s1);

        s.toLowerCase();
        System.out.println(s);

       s = s.replace("ll", "tl");
        System.out.println(s);

        s = s.strip();
        System.out.println(s);

        s =s.substring(3,9);
        System.out.println(s);


       // "hello world"
       String s1 = s.substring(6);
        System.out.println(s1);

        s = "Hello course QA";
       String[] ar = s.split(" ");
      //           0         1       2
       //ar-> ["Hello"] ["course"]["QA"]
        for (String st: ar) {
            System.out.println(st);
        }

        String s4 = "hello world";
       char[] ar1 =  s4.toCharArray();
       // ['h']['e']['l']........
        for (char sym: ar1){
            System.out.print(sym + " ");
        }

        String s5 = "bye";
        boolean res = s5.equals("by");
        System.out.println(res);
        s5.equalsIgnoreCase("BYE");
        System.out.println(res);









    }
}


/*
 s-> "hello"  "bye'
 */
