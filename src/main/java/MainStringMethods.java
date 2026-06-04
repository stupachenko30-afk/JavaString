public class MainStringMethods {
    public static void main(String[] args) {
        //          01234
        String s = "hello";
        boolean res = s.contains("ll");
        System.out.println(res);

        int i = s.indexOf("llo");
        System.out.println("i = " + i);

        i = s.lastIndexOf("l");
        System.out.println("i = " + i);

        s = " ";
        res = s.isBlank(); //or empty or only space or Tab
        System.out.println(res);

        res = s.isEmpty();// only empty -> s =""; not NULL
        System.out.println(res);

        int n = Integer.parseInt("12");
        System.out.println(n);
        //12
        String st = String.valueOf(12);
        // "12"

        int count = findChar("hello world", ' ');
        System.out.println("Count = " + count);
        res = isPalindrome("level");
        if (res == true)
        System.out.println("Palindrome");
        else
        System.out.println((" not Palindrome"));

    }

    public static boolean isPalindrome(String str){
        for (int i = 0, j = str.length()-1; i<j; i++, j--){
            char ci = str.charAt(i);
            char cj = str.charAt(j);
            if (ci != cj)
                return false;

        }
        return true;
    }






    /*
            i++
            01234    str.length() =5
    str -> "level"  "kazak" "anna"
                j--
       i=0 j=4  ci='l' cj='l'
       i=1 j=3  ci='e' cj='e'
     */


        public static int findChar(String str, char sym){
        int count = 0;
        for (int i =0; i < str.length(); i++) {
            char curr = str.charAt(i);
            if (curr == sym)
                count++;

        }
        return count;



    }
}
/*
HW6
public static void printCharIndex(String str, char sym)
str = "hello world" sum = 'l'
output
2 3 9


try  isPalindrome

3.Advance
substring_index(str a, str b)

public static int substringIndex (String s ,String sub)
return 3 if not exist return -1



 */